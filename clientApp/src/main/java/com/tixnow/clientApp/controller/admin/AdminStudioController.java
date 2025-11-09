package com.tixnow.clientApp.controller.admin;

import com.tixnow.clientApp.dto.StudioCreateRequest;
import com.tixnow.clientApp.dto.StudioDto;
import com.tixnow.clientApp.services.StudioApiService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin/ui/studios")
public class AdminStudioController {

    private final StudioApiService studioApiService;

    @ResponseBody
    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<StudioDto> list() {
        return studioApiService.list();
    }

    // @ResponseBody
    // @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    // public void createBulk(@RequestBody List<StudioCreateRequest> reqs) {
    // studioApiService.createBulk(reqs);
    // }

    // @ResponseBody
    // @PutMapping(value = "/{studioId}", consumes =
    // MediaType.APPLICATION_JSON_VALUE)
    // public void update(@PathVariable Long studioId, @RequestBody
    // StudioCreateRequest req) {
    // studioApiService.update(studioId, req);
    // }

    // @ResponseBody
    // @DeleteMapping("/{studioId}")
    // public void delete(@PathVariable Long studioId) {
    // studioApiService.delete(studioId);
    // }
}
