package ricciliao.fsp.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import ricciliao.fsp.service.FspService;
import ricciliao.x.component.CoreConstants;
import ricciliao.x.component.exception.AbstractException;
import ricciliao.x.component.payload.PayloadData;
import ricciliao.x.component.payload.SimplePayloadData;
import ricciliao.x.component.payload.response.Response;
import ricciliao.x.component.payload.response.ResponseUtils;
import ricciliao.x.fsp.FspConstants;
import ricciliao.x.fsp.FspTokenListDto;

@Tag(name = "FspController")
@RestController
@RequestMapping("/file")
public class FspController {

    private FspService fspService;

    @Autowired
    public void setFspService(FspService fspService) {
        this.fspService = fspService;
    }

    @Operation
    @PostMapping(value = "", consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
    public Response<PayloadData> create(@RequestHeader(name = CoreConstants.CONSUMER_ID) String consumer,
                                        @RequestPart(name = FspConstants.REQUEST_NAME_FILE) MultipartFile file) throws AbstractException {

        return ResponseUtils.success(fspService.create(consumer, file));
    }

    @Operation
    @PutMapping(value = "", consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
    public Response<PayloadData> update(@RequestHeader(name = CoreConstants.CONSUMER_ID) String consumer,
                                        @RequestPart(name = FspConstants.REQUEST_NAME_TOKEN) String token,
                                        @RequestPart(name = FspConstants.REQUEST_NAME_FILE) MultipartFile file) throws AbstractException {

        return ResponseUtils.success(fspService.update(consumer, token, file));
    }

    @Operation
    @DeleteMapping(value = "")
    public Response<PayloadData> delete(@RequestHeader(name = CoreConstants.CONSUMER_ID) String consumer,
                                        @RequestParam(name = FspConstants.REQUEST_NAME_TOKEN) String token) throws AbstractException {

        return ResponseUtils.success(SimplePayloadData.of(fspService.delete(consumer, token)));
    }

    @Operation
    @GetMapping(value = "")
    public Response<PayloadData> get(@RequestHeader(name = CoreConstants.CONSUMER_ID) String consumer,
                                     @RequestParam(name = FspConstants.REQUEST_NAME_TOKEN) String token) throws AbstractException {

        return ResponseUtils.success(fspService.get(consumer, token));
    }

    @Operation
    @PostMapping(value = "/batch", consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
    public Response<PayloadData> create(@RequestHeader(name = CoreConstants.CONSUMER_ID) String consumer,
                                        @RequestPart(name = FspConstants.REQUEST_NAME_FILE_ARRAY) MultipartFile[] fileArray) throws AbstractException {

        return ResponseUtils.success(SimplePayloadData.of(fspService.create(consumer, fileArray)));
    }

    @Operation
    @PutMapping(value = "/batch", consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
    public Response<PayloadData> update(@RequestHeader(name = CoreConstants.CONSUMER_ID) String consumer,
                                        @RequestPart(name = FspConstants.REQUEST_NAME_TOKEN_ARRAY) String[] tokenArray,
                                        @RequestPart(name = FspConstants.REQUEST_NAME_FILE_ARRAY) MultipartFile[] fileArray) throws AbstractException {

        return ResponseUtils.success(SimplePayloadData.of(fspService.update(consumer, tokenArray, fileArray)));
    }

    @Operation
    @PostMapping(value = "/batch/delete")
    public Response<PayloadData> delete(@RequestHeader(name = CoreConstants.CONSUMER_ID) String consumer,
                                        @RequestBody FspTokenListDto requestDto) throws AbstractException {

        return ResponseUtils.success(SimplePayloadData.of(fspService.delete(consumer, requestDto.getTokenList().toArray(new String[0]))));
    }

    @Operation
    @PostMapping(value = "/list")
    public Response<PayloadData> list(@RequestHeader(name = CoreConstants.CONSUMER_ID) String consumer,
                                      @RequestBody FspTokenListDto requestDto) throws AbstractException {

        return ResponseUtils.success(SimplePayloadData.of(fspService.list(consumer, requestDto.getTokenList().toArray(new String[0]))));
    }

}