package org.liu.storage;

import lombok.RequiredArgsConstructor;
import org.liu.common.Constants;
import org.liu.common.Storage;
import org.springframework.web.bind.annotation.*;

/**
 * @Author lzs
 * @Date 2023/9/2 9:34
 **/
@RequiredArgsConstructor
@RequestMapping("storage")
@RestController
public class StorageController {

    private final StorageService storageService;

    @PostMapping
    public void save(@RequestBody Storage storage, @RequestHeader(Constants.HEADER_EXECUTION_ID) String executionId){
        storageService.save(storage, executionId);
    }

    @PutMapping
    public void edit(@RequestBody Storage storage, @RequestHeader(Constants.HEADER_EXECUTION_ID) String executionId){
        storageService.edit(storage, executionId);
    }

}
