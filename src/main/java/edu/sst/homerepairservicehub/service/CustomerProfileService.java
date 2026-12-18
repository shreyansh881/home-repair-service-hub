package edu.sst.homerepairservicehub.service;

import edu.sst.homerepairservicehub.dto.CustomerProfileCreateRequest;
import edu.sst.homerepairservicehub.dto.CustomerProfilePatchRequest;
import edu.sst.homerepairservicehub.dto.CustomerProfileReplaceRequest;
import edu.sst.homerepairservicehub.dto.CustomerProfileResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerProfileService {

    public CustomerProfileResponse create(CustomerProfileCreateRequest request) {
        throw new UnsupportedOperationException("CustomerProfileService.create is not implemented yet");
    }

    public List<CustomerProfileResponse> findAll() {
        throw new UnsupportedOperationException("CustomerProfileService.findAll is not implemented yet");
    }

    public CustomerProfileResponse findById(Long id) {
        throw new UnsupportedOperationException("CustomerProfileService.findById is not implemented yet");
    }

    public CustomerProfileResponse replace(Long id, CustomerProfileReplaceRequest request) {
        throw new UnsupportedOperationException("CustomerProfileService.replace is not implemented yet");
    }

    public CustomerProfileResponse patch(Long id, CustomerProfilePatchRequest request) {
        throw new UnsupportedOperationException("CustomerProfileService.patch is not implemented yet");
    }

    public List<CustomerProfileResponse> searchByTag(String tag) {
        throw new UnsupportedOperationException("CustomerProfileService.searchByTag is not implemented yet");
    }
}
