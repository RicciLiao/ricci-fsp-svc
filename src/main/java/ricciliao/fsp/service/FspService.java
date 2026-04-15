package ricciliao.fsp.service;

import org.springframework.web.multipart.MultipartFile;
import ricciliao.x.component.exception.AbstractException;
import ricciliao.x.fsp.FspContentDto;
import ricciliao.x.fsp.FspSavingDto;

import java.util.List;

public interface FspService {

    FspSavingDto create(String consumer, MultipartFile file) throws AbstractException;

    FspSavingDto update(String consumer, String token, MultipartFile file) throws AbstractException;

    boolean delete(String consumer, String token) throws AbstractException;

    FspContentDto get(String consumer, String token) throws AbstractException;

    List<FspSavingDto> create(String consumer, MultipartFile[] fileArray) throws AbstractException;

    List<FspSavingDto> update(String consumer, String[] tokenArray, MultipartFile[] fileArray) throws AbstractException;

    boolean delete(String consumer, String[] tokenArray) throws AbstractException;

    List<FspContentDto> list(String consumer, String[] tokenArray) throws AbstractException;

}
