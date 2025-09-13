package com.cl.controller;
import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.request.AlipayTradePagePayRequest;
import com.alipay.easysdk.factory.Factory;
import com.cl.annotation.IgnoreAuth;
import com.cl.entity.AliPay;
import com.cl.utils.AliPayConfig;
import com.cl.controller.AliPayController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.HashMap;
import java.util.Map;

// 完整版 sdk 解决了  subject中文乱码问题
@RestController
@RequestMapping("/alipay")
public class AliPayController {
    @Autowired
    private AliPayConfig aliPayConfig;

    @IgnoreAuth
    @GetMapping("/pay") // &subject=xxx&traceNo=xxx&totalAmount=xxx
    public void pay(AliPay aliPay, HttpServletResponse httpResponse) throws Exception {
        aliPayConfig.init();
        String GATEWAY_URL = "https://openapi-sandbox.dl.alipaydev.com/gateway.do";
        String FORMAT = "JSON";
        String CHARSET = "utf-8";
        String SIGN_TYPE = "RSA2";

        String ALIPAY_PUBLIC_KEY = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAk6CtDLxS5vYwwMgg+R06BCVhFk6XTwlZYFGeEZnx6RqodYrb4FPVRzf+Ep27feUc6CUvNcPJAjpkeCBUJvi8oa1vzynBREZBMeo0U9htt7M9jEW/2rrs62zDkhTCFaHjiODliYvf3xsPQHrWz24cqDTZYmRsxO6zAxY5KYcGgyR0g1SZR+zljWlR3Dyal/bbt3msKuxv4j4Bb9uAJYF+4naLVUXINUe0QLEn5q4Y1LDg/c7QhJzXWv2V0abd/+paUbrGu7Y0Z85LUrXZmL+kOuIKc1xMp7vH1xSBjVB4y+K29gyGAy7FfWuU+qj8gyoBiMdpMDhCO+goblR439vW+wIDAQAB";
        String ALIPAY_PRIVATE_KEY = "MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQDHG9Vmw/jgSX3zahGC7ISkS0Od6GPFF/snT0q3xEFsRmmzjITaCdOe55T7L0xKMkSZfZ9tCNbAkE1jY2wDqiOD2Kr0mFJniJZujT0tFO0rtpwM591PZBWddY60MKs3MT9l8cTRdmCoZaLYcthNJk61QhMVLU8LZjMR7kU1vFYSKkIxq6/ntDKMTQxKqVf35u8ZgU9Ft8wjNQnHLdaivspoxiTbQwHNRMIDNHJY7Lh9jWtj1ovm3WVQGd540/HhCRie+yapjV9uG71mu3tfHHSRH5eDqjSOMOBeHeTVQmig/940Hh0jhygjC8kitngBuex/ZbhrTPHnBVB7vqYT/EWxAgMBAAECggEAJ1ArlprjLQXVxJYQ1xT0K6xgsXENIgFWKbDSQ+6QLFzKyhTYtmRyUFHRbLcuDQhX2yaer9yq6mKTpSggT6jsUkAZoSniO2cQrMteZORY3+Sycynk3KQaUHjBsHpblA45Qlu2TNVeyGEpAivK4ZDKwadGNUw46ztGoie1qqKBLByqiYWrNfFGbyvOfZqI7QxDdLSgBFpkbbTzqQqN6TU9N98dEEc6m9Fhhb2uNPKWufdT9oL4vA3HXOfp1zu843sRHnvjGfYoKZ7k0rfM0tXdvNyjq6BcIPjc9NhlkdGTNA1zGbLqgGkE6FFZlZwKrsv48poetrUyCXRGVAsVY6v7sQKBgQDyuE6YzNAc+zvSutEX6MUdTeepV2da+3rMg7yCS32iBOsv123tDEv1fhBNBqdQL5qvga1tq3YgPRjEMpPY0Tn5yd5HynxO6VY+lcpCNaaTr1B5p68f1iIm9hut4pcos0ACfzadmEk0vTDegc9u9NErrWQNVYzjKeZKBZ31ZpMedwKBgQDSAK3zgJGyo8cfQufealnB8wHu36BudnBhOu52NxBIp6q+5iaw02kQb1DbmF5XW9XPyfdvwoPtk9l7JuHEZ0DnaFyzY9RTjMhgAECarr+zFp+0XigIvkodtwmGwDK1LH17LfCsgXBVVwMoiEJuDIpFjpo2qWq8YvD5KRoX+PT/FwKBgBXNhonlRACGdN4+F9A9AY/bUqb8ifU7R9GdN87Adz2ZkYLPqDk19JDNzSsOIPNsA0omrOyADXFh65qcLHm6eam9f3EVeEsiXLPsgqml5hu4ENOMw4dpldHII75f71Ihn+tZgA9yAYlyQTSLlpWR+kQhJC6qc6hoOB6IGKNVnnuLAoGBAKeCiz7Uq2NHaKnzAGlVg8tFP6F/F8WFDBdCnrwFKCQMOhKUGwCpYgEOCf1gCMC+LErW21x2WC3F5ZBqb2PuyMLNaERfuRn8DkklamL4SUldHn8NK/ntb8lMG3k1Dj2eA2miN3wis6wfABHwvqxxrEnXegNoGA+1DGpy8rF0kFh5AoGAGHYRDPkQBHuObZ6k4hrOSo10IA629AgDF+UEi7fY7wQ0jPqFU/eIUqbNORSujfRFaTTZA0QIBg7PB+LaWgWs5ZkP/GnWUiuaQvHzKRnNER4Mz32L/Obvwe0m3miexKK1SaEHY+QF5meh3ciYIF8jiNnQOnePNWGXI078mgN3tMk=";
        AlipayClient alipayClient = new DefaultAlipayClient(GATEWAY_URL, aliPayConfig.getAppId(),
                ALIPAY_PRIVATE_KEY, FORMAT, CHARSET, ALIPAY_PUBLIC_KEY, SIGN_TYPE);
        AlipayTradePagePayRequest request = new AlipayTradePagePayRequest();
        request.setNotifyUrl(aliPayConfig.getNotifyUrl());
        request.setBizContent("{\"out_trade_no\":\"" + aliPay.getTraceNo() + "\","
                + "\"total_amount\":\"" + aliPay.getTotalAmount() + "\","
                + "\"subject\":\"" + aliPay.getSubject() + "\","
                + "\"product_code\":\"FAST_INSTANT_TRADE_PAY\"}");
        String form = "";
        try {
            form = alipayClient.pageExecute(request).getBody(); // 调用SDK生成表单
        } catch (AlipayApiException e) {
            e.printStackTrace();
        }
        httpResponse.setContentType("text/html;charset=" + CHARSET);
        httpResponse.getWriter().write(form);// 直接将完整的表单html输出到页面
        httpResponse.getWriter().flush();
        httpResponse.getWriter().close();
    }

}
