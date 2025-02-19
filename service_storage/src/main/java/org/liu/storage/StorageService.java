package org.liu.storage;

import lombok.RequiredArgsConstructor;
import org.liu.common.Storage;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * @Author lzs
 * @Date 2023/9/2 9:30
 **/
@Transactional
@RequiredArgsConstructor
@Service
public class StorageService {

    private final StorageRepository storageRepository;

    public void save(Storage storage) {
        storageRepository.save(storage);
    }

    public void edit(Storage storage) {
        storageRepository.save(storage);
        if (storage.getQuantity() == 8) {
            throw new RuntimeException("存储服务编辑失败，storageId=" + storage.getId());
        }
    }
}
