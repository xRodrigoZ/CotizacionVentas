package com.mx.global.project.entity;

import java.io.Serializable;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FoliosF01Id implements Serializable {
    private String tipDoc;
    private String serie;
}
