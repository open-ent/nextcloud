package fr.openent.nextcloud.helper;

import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class DesktopConfigHelperTest {

    @Test
    public void distinctUai_nettoieMajusculesEtDoublons() {
        assertEquals(Arrays.asList("0291104T", "0290642R"),
                DesktopConfigHelper.distinctUai(Arrays.asList(" 0291104t", "0290642R", "0291104T", "", null)));
    }

    @Test
    public void distinctUai_sansUaiRienNEstCree() {
        assertTrue(DesktopConfigHelper.distinctUai(null).isEmpty());
        assertTrue(DesktopConfigHelper.distinctUai(Collections.<String>emptyList()).isEmpty());
    }

    @Test
    public void isProtectedSyncFolder_racineSeulement() {
        final java.util.List<String> noms = Collections.singletonList("ENT_PARTAGE_UAI_0291104T");
        assertTrue(DesktopConfigHelper.isProtectedSyncFolder(noms, "/ENT_PARTAGE_UAI_0291104T/"));
        assertTrue(DesktopConfigHelper.isProtectedSyncFolder(noms, "ent_partage_uai_0291104t"));
        assertFalse(DesktopConfigHelper.isProtectedSyncFolder(noms, "ENT_PARTAGE_UAI_0291104T/cours.docx"));
        assertFalse(DesktopConfigHelper.isProtectedSyncFolder(noms, "Autre"));
        assertFalse(DesktopConfigHelper.isProtectedSyncFolder(noms, null));
        assertFalse(DesktopConfigHelper.isProtectedSyncFolder(noms, "/"));
    }

    @Test
    public void isProtectedSyncFolder_uaiHorsSessionNonProtege() {
        // Seul le dossier d'un UAI de la session est protégé : celui d'un autre UAI reste supprimable.
        final java.util.List<String> noms = Collections.singletonList("ENT_PARTAGE_UAI_0291104T");
        assertFalse(DesktopConfigHelper.isProtectedSyncFolder(noms, "ENT_PARTAGE_UAI_0014147L"));
        assertFalse(DesktopConfigHelper.isProtectedSyncFolder(Collections.<String>emptyList(), "ENT_PARTAGE_UAI_0291104T"));
    }
}
