package ServiceClass;

import exception.InvalidRequestException;
import Model.Data;
import RepositoryInterface.ServiceRequestRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceClass {

    public static final String DEFAULT_STATUS = "Pending";

    public static final List<String> REQUEST_TYPES =
            List.of("Property Rates", "Infrastructure", "Other");

    private final ServiceRequestRepository serviceRequestRepository;

    public ServiceClass(ServiceRequestRepository serviceRequestRepository) {
        this.serviceRequestRepository = serviceRequestRepository;
    }

    // Add a new request.
    
    public Data addRequest(Data request) {
        if (request == null) {
            throw new InvalidRequestException("Request body is missing.");
        }
        if (isBlank(request.getStatus())) {
            request.setStatus(DEFAULT_STATUS);
        }
        validate(request);
        return serviceRequestRepository.save(request);
    }

    // Retrieve request 
     
    public List<Data> getAllRequests() {
        return serviceRequestRepository.findAll(Sort.by(Sort.Direction.DESC, "requestId"));
    }

    /** Find by id. */
    public Data getRequestById(Integer requestId) {
        if (requestId == null) {
            return null;
        }
        return serviceRequestRepository.findById(requestId).orElse(null);
    }

    /** Update an existing request. */
    public Data updateRequest(Integer requestId, Data updated) {
        if (requestId == null || updated == null || !serviceRequestRepository.existsById(requestId)) {
            return null;
        }
        updated.setRequestId(requestId);
        if (isBlank(updated.getStatus())) {
            updated.setStatus(DEFAULT_STATUS);
        }
        validate(updated);
        return serviceRequestRepository.save(updated);
    }

    /** Delete by id. Returns false when no request with that id exists. */
    public boolean deleteRequest(Integer requestId) {
        if (requestId == null || !serviceRequestRepository.existsById(requestId)) {
            return false;
        }
        serviceRequestRepository.deleteById(requestId);
        return true;
    }

    /** Checks the request and trims its text fields; throws InvalidRequestException if it is not valid. */
    private void validate(Data r) {
        if (isBlank(r.getCitizenFirstName()) || isBlank(r.getCitizenLastName())
                || isBlank(r.getRequestType()) || isBlank(r.getDescription())) {
            throw new InvalidRequestException(
                    "citizenFirstName, citizenLastName, requestType and description are required.");
        }

        r.setCitizenFirstName(r.getCitizenFirstName().trim());
        r.setCitizenLastName(r.getCitizenLastName().trim());
        r.setRequestType(r.getRequestType().trim());
        r.setDescription(r.getDescription().trim());
        r.setStatus(r.getStatus().trim());

        if (!REQUEST_TYPES.contains(r.getRequestType())) {
            throw new InvalidRequestException("requestType must be one of: " + String.join(", ", REQUEST_TYPES) + ".");
        }
        if (r.getCitizenFirstName().length() > 35 || r.getCitizenLastName().length() > 35) {
            throw new InvalidRequestException("Names must be 35 characters or fewer.");
        }
        if (r.getDescription().length() > 750) {
            throw new InvalidRequestException("Description must be 750 characters or fewer.");
        }
        if (r.getStatus().length() > 15) {
            throw new InvalidRequestException("Status must be 15 characters or fewer.");
        }
    }

    private boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}
