package fr.openent.nextcloud.helper;

import io.vertx.core.json.JsonObject;
import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

public class DesktopConfigHelperTest {

    private static JsonObject s(String id, String uai, String name) {
        return new JsonObject().put("id", id).put("UAI", uai).put("name", name);
    }

    @Test
    public void lePremierEtablissementAvecUaiEstRetenuMemeSiCeNestPasLePremier() {
        // Cas réel : le premier établissement n'a pas d'UAI, le second oui → « ENT_PARTAGE_UAI_0291104T », jamais « ENT_PARTAGE_UAI_ ».
        final JsonObject chosen = DesktopConfigHelper.chooseSyncStructure(
                Arrays.asList(s("a", null, null), s("b", "0291104t", "Collège")));
        assertEquals("b", chosen.getString("id"));
    }

    @Test
    public void sansUaiOnRetientLePremierNomExploitable() {
        final JsonObject chosen = DesktopConfigHelper.chooseSyncStructure(
                Arrays.asList(s("a", " ", "  "), s("b", null, "Collège Pierre Mendès France")));
        assertEquals("b", chosen.getString("id"));
    }

    @Test
    public void sansUaiNiNomAucunDossier() {
        assertNull(DesktopConfigHelper.chooseSyncStructure(Arrays.asList(s("a", null, null), s("b", "", "---"))));
        assertNull(DesktopConfigHelper.chooseSyncStructure(Collections.<JsonObject>emptyList()));
        assertNull(DesktopConfigHelper.chooseSyncStructure(null));
    }
}
