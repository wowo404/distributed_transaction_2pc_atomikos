package org.liu.entrance.service;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Author lzs
 * @Date 2023/9/2 16:46
 **/
@RequiredArgsConstructor
@RequestMapping("caller")
@RestController
public class CallerController {

    private final CallerService callerService;

    @GetMapping("/{age}/{amount}/{quantity}")
    public void call(@PathVariable Integer age, @PathVariable Double amount, @PathVariable Integer quantity) {
        callerService.call(age, amount, quantity);
    }

}
