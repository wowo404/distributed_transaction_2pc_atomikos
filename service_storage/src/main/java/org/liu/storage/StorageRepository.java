package org.liu.storage;

import org.liu.common.Storage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @Author lzs
 * @Date 2023/9/2 10:37
 **/
@Repository
public interface StorageRepository extends JpaRepository<Storage, Long> {
}