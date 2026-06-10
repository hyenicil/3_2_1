package com.game79._3_2_1.team.dto.response;

import com.game79._3_2_1.national.dto.response.NationalIdAndNameResponse;

public record TeamDtoResponse(
        Long id,
        String name,
        NationalIdAndNameResponse national
) {
}
