package org.liu.storage;

import lombok.RequiredArgsConstructor;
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
    public void save(@RequestBody Storage storage) {
        storageService.save(storage);
    }

    @PutMapping
    public void edit(@RequestBody Storage storage) {
        storageService.edit(storage);
    }

}
