package edu.sst.homerepairservicehub.service;

import edu.sst.homerepairservicehub.dto.RepairRequestCreateRequest;
import edu.sst.homerepairservicehub.dto.RepairRequestPatchRequest;
import edu.sst.homerepairservicehub.dto.RepairRequestReplaceRequest;
import edu.sst.homerepairservicehub.dto.RepairRequestResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RepairRequestService {

    public RepairRequestResponse create(RepairRequestCreateRequest request) {
        throw new UnsupportedOperationException("RepairRequestService.create is not implemented yet");
    }

    public List<RepairRequestResponse> findAll() {
        throw new UnsupportedOperationException("RepairRequestService.findAll is not implemented yet");
    }

    public RepairRequestResponse findById(Long id) {
        throw new UnsupportedOperationException("RepairRequestService.findById is not implemented yet");
    }

    public RepairRequestResponse replace(Long id, RepairRequestReplaceRequest request) {
        throw new UnsupportedOperationException("RepairRequestService.replace is not implemented yet");
    }

    public RepairRequestResponse patch(Long id, RepairRequestPatchRequest request) {
        throw new UnsupportedOperationException("RepairRequestService.patch is not implemented yet");
    }

    public List<RepairRequestResponse> searchByTag(String tag) {
        throw new UnsupportedOperationException("RepairRequestService.searchByTag is not implemented yet");
    }

    public List<RepairRequestResponse> findByOwnerId(Long ownerId) {
        throw new UnsupportedOperationException("RepairRequestService.findByOwnerId is not implemented yet");
    }
}
