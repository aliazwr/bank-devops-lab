package com.lab.bankdevopslab;

import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class AccountController {

    @GetMapping("/accounts")
    public List<Map<String, Object>> accounts() {
        return List.of(
            Map.of("accountNo", "1001", "owner", "Budi", "balance", 7500000),
            Map.of("accountNo", "1002", "owner", "Sari", "balance", 12000000)
        );
    }
}
