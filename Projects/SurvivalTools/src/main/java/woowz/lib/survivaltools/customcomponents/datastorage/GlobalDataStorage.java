package woowz.lib.survivaltools.customcomponents.datastorage;

import woowz.lib.survivaltools.enums.ProjectTypes;

public class GlobalDataStorage extends DataStorage {
    public GlobalDataStorage() {}

    /* Тип проекта */
    public ProjectTypes ProjectType = ProjectTypes.Empty;
    /* Включён режим строительства? */
    public boolean BuildMode = true;
}
