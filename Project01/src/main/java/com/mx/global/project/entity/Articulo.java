package com.mx.global.project.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "INVE01")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Articulo {

    @Id
    @Column(name = "CVE_ART", length = 16, nullable = false)
    private String cveArt;

    @Column(name = "DESCR", length = 40)
    private String descr;

    @Column(name = "LIN_PROD", length = 5)
    private String linProd;

    @Column(name = "CON_SERIE", length = 1)
    private String conSerie;

    @Column(name = "UNI_MED", length = 10)
    private String uniMed;

    @Column(name = "UNI_EMP")
    private Double uniEmp;

    @Column(name = "CTRL_ALM", length = 10)
    private String ctrlAlm;

    @Column(name = "TIEM_SURT")
    private Integer tiemSurt;

    @Column(name = "STOCK_MIN")
    private Double stockMin;

    @Column(name = "STOCK_MAX")
    private Double stockMax;

    @Column(name = "TIP_COSTEO", length = 1)
    private String tipCosteo;

    @Column(name = "NUM_MON")
    private Integer numMon;

    @Column(name = "FCH_ULTCOM")
    private LocalDateTime fchUltcom;

    @Column(name = "COMP_X_REC")
    private Double compXRec;

    @Column(name = "FCH_ULVTTA")
    private LocalDateTime fchUlvtta;

    @Column(name = "PEND_SURT")
    private Double pendSurt;

    @Column(name = "EXIST")
    private Double exist;

    @Column(name = "COSTO_PROM")
    private Double costoProm;

    @Column(name = "ULT_COSTO")
    private Double ultCosto;

    // El esquema reporta TIPO_ELE como INTEGER; renombrado a CVE_OBS según indicación
    @Column(name = "CVE_OBS")
    private Integer cveObs;

    // El segundo TIPO_ELE es VARCHAR(1)
    @Column(name = "TIPO_ELE", length = 1)
    private String tipoEle;

    @Column(name = "ALTURA")
    private Double altura;

    @Column(name = "FAC_CONV")
    private Double facConv;

    @Column(name = "APART")
    private Double apart;

    @Column(name = "CON_LOTE", length = 1)
    private String conLote;

    @Column(name = "CON_PEDIMENTO", length = 1)
    private String conPedimento;

    @Column(name = "PESO")
    private Double peso;

    @Column(name = "VOLUMEN")
    private Double volumen;

    @Column(name = "CVE_ESQIMPU")
    private Integer cveEsqimpu;

    @Column(name = "CVE_BITA")
    private Integer cveBita;

    @Column(name = "VTAS_ANL_C")
    private Double vtasAnlC;

    @Column(name = "VTAS_ANL_M")
    private Double vtasAnlM;

    @Column(name = "COMP_ANL_C")
    private Double compAnlC;

    @Column(name = "COMP_ANL_M")
    private Double compAnlM;

    @Column(name = "PREFIJO", length = 3)
    private String prefijo;

    @Column(name = "TALLA", length = 8)
    private String talla;

    @Column(name = "COLOR", length = 8)
    private String color;

    @Column(name = "CUENT_CONT", length = 28)
    private String cuentCont;

    @Column(name = "CVE_IMAGEN", length = 16)
    private String cveImagen;

    @Column(name = "BLK_CST_ART", length = 1)
    private String blkCstArt;

    @Column(name = "STATUS", length = 1)
    private String status;

    @Column(name = "APL_MAN_IEPS")
    private Integer aplManIeps;

    @Column(name = "APL_MAN_IMP")
    private Integer aplManImp;

    @Column(name = "CUOTA_IEPS")
    private Double cuotaIeps;

    @Column(name = "UUID", length = 50)
    private String uuid;

    @Column(name = "VERSION_SINC")
    private LocalDateTime versionSinc;

    @Column(name = "VERSION_SINC_FECHA_IMG")
    private LocalDateTime versionSincFechaImg;

    @Column(name = "CVE_PRODSERV", length = 8)
    private String cveProdserv;

    @Column(name = "CVE_UNIDAD", length = 4)
    private String cveUnidad;

    @Column(name = "EDO_PUBL_ML", length = 1)
    private String edoPublMl;

    @Column(name = "CVE_PUBL_ML", length = 20)
    private String cvePublMl;

    @Column(name = "CONDICION_ML", length = 5)
    private String condicionMl;

    @Column(name = "TIPO_PUBL_ML", length = 12)
    private String tipoPublMl;

    @Column(name = "MODO_ENVIO_ML", length = 5)
    private String modoEnvioMl;

    @Column(name = "LARGO_ML")
    private Double largoMl;

    @Column(name = "ALTO_ML")
    private Double altoMl;

    @Column(name = "ANCHO_ML")
    private Double anchoMl;

    @Column(name = "ENVIO_ML", length = 30)
    private String envioMl;

    @Column(name = "CATEG_ML", length = 60)
    private String categMl;

    @Column(name = "CAMPOS_CATEG_ML", length = 3000)
    private String camposCategMl;

    @Column(name = "DISPONIBLE_PUBL", length = 1)
    private String disponiblePubl;

    @Column(name = "CVE_CATE_ML", length = 20)
    private String cveCateMl;

    @Column(name = "LAST_UPDATE_ML", length = 30)
    private String lastUpdateMl;

    @Column(name = "F_CREA_ML")
    private LocalDateTime fCreaMl;

    @Lob
    @Column(name = "IMAGEN_ML")
    private String imagenMl;

    @Column(name = "EN_CATALOGO", length = 1)
    private String enCatalogo;

    @Column(name = "ID_CATALOGO", length = 30)
    private String idCatalogo;

    @Column(name = "TITULO_ML", length = 300)
    private String tituloMl;

    @Lob
    @Column(name = "MAT_PELI")
    private String matPeli;

    @Column(name = "FRACC_ARANC", length = 10)
    private String fraccAranc;

    @Column(name = "UNI_ADUANA", length = 2)
    private String uniAduana;

    @Column(name = "FAC_UNID_CCE")
    private Double facUnidCce;

    @Lob
    @Column(name = "DESC_ESPECIFICA")
    private String descEspecifica;
}
