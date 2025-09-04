package ru.yandex.practicum.catsgram.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.Instant;

@EqualsAndHashCode(of = { "id" })
class Image {
    Long id;
    Long postId;
    String originalFileName;
    String filePath;
}
