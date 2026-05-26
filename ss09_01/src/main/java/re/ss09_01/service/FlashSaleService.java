package re.ss09_01.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class FlashSaleService {

    private static final Logger logger =
            LoggerFactory.getLogger(FlashSaleService.class);

    public void applyDiscount(String userId, String code) {

        logger.info(
                "Đang xử lý mã: {} cho user: {}",
                code,
                userId
        );

        try {

            // logic xử lý

            logger.info("Thành công!");

        } catch (Exception e) {

            logger.error(
                    "Lỗi khi áp dụng mã: {} cho user: {}",
                    code,
                    userId,
                    e
            );
        }
    }
}
