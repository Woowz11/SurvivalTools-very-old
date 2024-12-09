package woowz_brigadir.lib.survivaltools.enums;

/* Прочность блока (большую часть блока) */
public enum BlockHardness {
    GenerateAutomatical,  /* Автоматический выбор из других свойств  */
    likePAPER,            /* Рвётся как бумага                       */
    likePLANT,            /* Рвётся как растение                     */
    likeCLOTH,            /* Рвётся как ткань                        */
    likeGLASS,            /* Разбивается как стекло                  */
    likePLASTER,          /* Разбивается как гипс                    */
    likePLASTIC,          /* Ломается как пластик                    */
    likeWOOD,             /* Ломается как древесина                  */
    likeSTONE,            /* Разрушается как камень                  */
    likeGOLD,             /* Гнётся как золото                       */
    likeIRON,             /* Гнётся как железо                       */
    likeTITAN,            /* Гнётся как титан                        */
    likeDIAMOND,          /* Разрушается как алмаз                   */
    likePOWERFULLDIAMOND, /* Разрушается как крутой алмаз            */
    likeBEDROCK,          /* Разрушается как бедрок (ооочень тяжело) */
    Unbreakable           /* Не разрушаемый                          */
}
