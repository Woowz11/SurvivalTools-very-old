package woowz_brigadir.lib.survivaltools.enums;

/* Электропроводимость блока */
public enum BlockEC {
    GenerateAutomatical, /* Автоматический выбор из других свойств */
    None,                /* Не проводит ток    (резина)            */
    VeryBad,             /* Очень плохо        (вода)              */
    Bad,                 /* Плохо              (мясо)              */
    Normal,              /* Нормально          (железо)            */
    Good,                /* Хорошо             (медь)              */
    VeryGood,            /* Очень хорошо       (золото)            */
    Fully                /* 100% тока проводит (?)                 */
}
