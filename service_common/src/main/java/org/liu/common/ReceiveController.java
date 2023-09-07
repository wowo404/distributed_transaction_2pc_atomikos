package org.liu.common;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Author lzs
 * @Date 2023/9/2 14:34
 **/
@RequiredArgsConstructor
@RequestMapping("receive")
@RestController
public class ReceiveController {

    private final ReceiveService receiveService;

    @GetMapping("/{executionId}/{status}")
    public void receive(@PathVariable String executionId, @PathVariable Boolean status) {
        receiveService.receive(executionId, status);
    }

}
