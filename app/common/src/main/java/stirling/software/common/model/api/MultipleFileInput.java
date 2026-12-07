package stirling.software.common.model.api;

import org.springframework.web.multipart.MultipartFile;

public interface MultipleFileInput {
    MultipartFile[] getFileInput();

    void setFileInput(MultipartFile[] files);
}
