package cn.enilu.flash.service.api.express.kdniao;

import cn.enilu.flash.utils.JsonUtil;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

/**
 * @author ：enilu
 * @date ：Created in 2020/6/1 0:22
 */
@Data
public class KdniaoResponse {
    @JsonProperty("LogisticCode")
    private String logisticCode;
    @JsonProperty("ShipperCode")
    private String shipperCode;
    @JsonProperty("EBusinessID")
    private String eBusinessID;
    @JsonProperty("Success")
    private Boolean success;
    @JsonProperty("State")
    private String state;
    @JsonProperty("StateEx")
    private String stateEx;
    @JsonProperty("Location")
    private String location;
    @JsonProperty("Traces")
    private List<Trace> traces;


}
