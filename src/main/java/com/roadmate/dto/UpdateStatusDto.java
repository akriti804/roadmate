package com.roadmate.dto;

import com.roadmate.enums.RequestStatus;
import lombok.Data;

@Data
public class UpdateStatusDto {

    private Long requestId;

    private RequestStatus status;
}