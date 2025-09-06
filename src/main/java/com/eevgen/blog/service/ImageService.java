package com.eevgen.blog.service;

import org.springframework.mock.web.MockMultipartFile;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

@Service
public class ImageService {

    public MultipartFile cropToSquare(MultipartFile file) throws IOException {

        BufferedImage originalImage = ImageIO.read(file.getInputStream());
        if (originalImage == null)
            throw new NullPointerException("File is not an image");

        int width = originalImage.getWidth();
        int height = originalImage.getHeight();
        int squareSize = Math.min(width, height);

        int x =  (width - squareSize) / 2;
        int y = (height - squareSize) / 2;

        BufferedImage croppedImage = originalImage.getSubimage(x, y,
                squareSize, squareSize);

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(croppedImage, "jpg", baos);

        return new MockMultipartFile(
                file.getName(),
                file.getOriginalFilename(),
                "jpg",
                baos.toByteArray()
        );

    }

}
