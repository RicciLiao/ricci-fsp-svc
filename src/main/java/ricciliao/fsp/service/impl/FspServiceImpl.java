package ricciliao.fsp.service.impl;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import ricciliao.fsp.common.FspSecondaryCodeEnum;
import ricciliao.fsp.configuration.FspAutoProperties;
import ricciliao.fsp.pojo.bo.FspFilePathBo;
import ricciliao.fsp.pojo.bo.FspFileTokenBo;
import ricciliao.fsp.service.FspService;
import ricciliao.fsp.utils.FspUtils;
import ricciliao.x.component.exception.AbstractException;
import ricciliao.x.component.exception.ParameterException;
import ricciliao.x.component.exception.UnexpectedException;
import ricciliao.x.component.random.RandomGenerator;
import ricciliao.x.fsp.FspContentDto;
import ricciliao.x.fsp.FspSavingDto;
import ricciliao.x.log.api.XLogger;
import ricciliao.x.log.api.XLoggerFactory;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.io.SequenceInputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;


@Service("fspService")
public class FspServiceImpl implements FspService {

    public static final XLogger xlogger = XLoggerFactory.getLogger(FspServiceImpl.class);

    private FspAutoProperties fspAutoProperties;

    @Autowired
    public void setFspAutoProperties(FspAutoProperties fspAutoProperties) {
        this.fspAutoProperties = fspAutoProperties;
    }

    @Override
    public FspSavingDto create(String consumer, MultipartFile file) throws AbstractException {
        FspFilePathBo pathBo = new FspFilePathBo(consumer);
        String filePath = fspAutoProperties.getPath() + pathBo.format();
        try {
            FileUtils.forceMkdir(new File(filePath));
        } catch (Exception e) {

            throw new UnexpectedException(FspSecondaryCodeEnum.FAILED_TO_UPLOAD, e);
        }
        String fileName = RandomGenerator.nextString(10).clear(true).generate();
        File savingFile = new File(filePath + File.separator + fileName);
        String header = file.getOriginalFilename() + "\n";
        InputStream headerStream = new ByteArrayInputStream(header.getBytes(StandardCharsets.UTF_8));

        FspSavingDto dto = new FspSavingDto();
        dto.setName(file.getOriginalFilename());

        try {
            InputStream combinedStream = new SequenceInputStream(headerStream, file.getInputStream());
            FileUtils.copyInputStreamToFile(combinedStream, savingFile);
            dto.setToken(new FspFileTokenBo(fileName, pathBo.getDate()).format());
        } catch (Exception e) {
            xlogger.error(FspSecondaryCodeEnum.FAILED_TO_UPLOAD.getMessage(), e);
            dto.setMessage(FspSecondaryCodeEnum.FAILED_TO_UPLOAD.getMessage());
        }

        return dto;
    }

    @Override
    public FspSavingDto update(String consumer, String token, MultipartFile file) throws AbstractException {
        File existingFile = new File(fspAutoProperties.getPath() + FspUtils.parseFilePath(consumer, token));
        if (!existingFile.exists()) {

            throw new ParameterException(FspSecondaryCodeEnum.FILE_TOKEN_NOT_EXISTED);
        }
        FspSavingDto dto = this.create(consumer, file);
        if (StringUtils.isEmpty(dto.getToken())) {

            return dto;
        }
        this.delete(consumer, token);

        return dto;
    }

    @Override
    public boolean delete(String consumer, String token) throws AbstractException {
        File existingFile = new File(fspAutoProperties.getPath() + FspUtils.parseFilePath(consumer, token));
        if (!existingFile.exists()) {

            throw new ParameterException(FspSecondaryCodeEnum.FILE_TOKEN_NOT_EXISTED);
        }
        try {
            FileUtils.moveFile(existingFile, new File(existingFile.getAbsolutePath() + ".d"));
        } catch (Exception e) {

            throw new UnexpectedException(FspSecondaryCodeEnum.FAILED_TO_DELETE, e);
        }

        return true;
    }

    @Override
    public FspContentDto get(String consumer, String token) throws AbstractException {
        File existingFile = new File(fspAutoProperties.getPath() + FspUtils.parseFilePath(consumer, token));
        if (!existingFile.exists()) {

            throw new ParameterException(FspSecondaryCodeEnum.FILE_TOKEN_NOT_EXISTED);
        }
        try (InputStream inputStream = FileUtils.openInputStream(existingFile);
             ByteArrayOutputStream nameBuffer = new ByteArrayOutputStream();
             ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
            int b;
            while ((b = inputStream.read()) != -1 && b != '\n') {
                nameBuffer.write(b);
            }
            String name = nameBuffer.toString(StandardCharsets.UTF_8);
            byte[] buffer = new byte[8192];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }
            FspContentDto dto = new FspContentDto();
            dto.setName(name);
            dto.setContent(outputStream.toByteArray());

            return dto;
        } catch (Exception e) {

            throw new UnexpectedException(FspSecondaryCodeEnum.FAILED_TO_READ_FILE, e);
        }
    }


    @Override
    public List<FspSavingDto> create(String consumer, MultipartFile[] fileArray) throws AbstractException {
        List<FspSavingDto> result = new ArrayList<>(fileArray.length);
        for (MultipartFile file : fileArray) {
            result.add(this.create(consumer, file));
        }

        return result;
    }

    @Override
    public List<FspSavingDto> update(String consumer, String[] tokenArray, MultipartFile[] fileArray) throws AbstractException {
        List<FspSavingDto> result = new ArrayList<>(tokenArray.length);
        for (int i = 0; i < tokenArray.length; i++) {
            result.add(this.update(consumer, tokenArray[i], fileArray[i]));
        }

        return result;
    }

    @Override
    public boolean delete(String consumer, String[] tokenArray) throws AbstractException {
        for (String token : tokenArray) {
            this.delete(consumer, token);
        }

        return true;
    }

    @Override
    public List<FspContentDto> list(String consumer, String[] tokenArray) throws AbstractException {
        List<FspContentDto> result = new ArrayList<>(tokenArray.length);
        for (String token : tokenArray) {
            result.add(this.get(consumer, token));
        }

        return result;
    }

}