package com.tapiceria.service;

import com.tapiceria.dto.PortfolioDTO;
import com.tapiceria.model.PortfolioImage;
import com.tapiceria.model.PortfolioItem;
import com.tapiceria.repository.PortfolioImageRepository;
import com.tapiceria.repository.PortfolioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PortfolioService {

    private final PortfolioRepository portfolioRepository;
    private final PortfolioImageRepository portfolioImageRepository;

    public List<PortfolioDTO> getAllPortfolio() {
        return portfolioRepository.findAllOrderByCreatedAtDesc().stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
    }

    public PortfolioDTO getPortfolioById(Long id) {
        PortfolioItem item = portfolioRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Trabajo no encontrado: " + id));
        return toDTO(item);
    }

    @Transactional
    public PortfolioDTO createPortfolio(PortfolioDTO dto) {
        PortfolioItem item = PortfolioItem.builder()
            .title(dto.getTitle())
            .description(dto.getDescription())
            .clientName(dto.getClientName())
            .build();
        item = portfolioRepository.save(item);
        return toDTO(item);
    }

    @Transactional
    public PortfolioDTO updatePortfolio(Long id, PortfolioDTO dto) {
        PortfolioItem item = portfolioRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Trabajo no encontrado: " + id));
        
        item.setTitle(dto.getTitle());
        item.setDescription(dto.getDescription());
        item.setClientName(dto.getClientName());
        
        item = portfolioRepository.save(item);
        return toDTO(item);
    }

    @Transactional
    public void deletePortfolio(Long id) {
        portfolioRepository.deleteById(id);
    }

    @Transactional
    public PortfolioDTO addImageToPortfolio(Long portfolioId, String imageUrl) {
        PortfolioItem item = portfolioRepository.findById(portfolioId)
            .orElseThrow(() -> new RuntimeException("Trabajo no encontrado: " + portfolioId));
        
        PortfolioImage image = PortfolioImage.builder()
            .portfolioItem(item)
            .imageUrl(imageUrl)
            .displayOrder(item.getImages().size())
            .build();
        
        item.addImage(image);
        portfolioRepository.save(item);
        
        return toDTO(item);
    }

    public List<PortfolioDTO> getAllPortfolioAdmin() {
        return portfolioRepository.findAllOrderByCreatedAtDesc().stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
    }

    private PortfolioDTO toDTO(PortfolioItem item) {
        List<String> imageUrls = item.getImages().stream()
            .map(PortfolioImage::getImageUrl)
            .collect(Collectors.toList());
        
        return PortfolioDTO.builder()
            .id(item.getId())
            .title(item.getTitle())
            .description(item.getDescription())
            .clientName(item.getClientName())
            .imageUrls(imageUrls)
            .build();
    }
}