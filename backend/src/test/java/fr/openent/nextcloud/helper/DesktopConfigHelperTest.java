package fr.openent.nextcloud.helper;

import io.vertx.core.json.JsonObject;
import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class DesktopConfigHelperTest {

    private static JsonObject s(String id, String uai, String name) {
        return new JsonObject().put("id", id).put("UAI", uai).put("name", name);
    }

    @Test
    public void unDossierParUaiPourUnUtilisateurMultiSites() {
        // Cas réel : un établissement sans UAI puis deux avec UAI → deux dossiers, jamais « ENT_PARTAGE_UAI_ » seul.
        final List<JsonObject> r = DesktopConfigHelper.structuresWithUai(
                Arrays.asList(s("a", null, "Sans code"), s("b", "0291104t", "Collège"), s("c", "0290642R", "École")));
        assertEquals(2, r.size());
        assertEquals("b", r.get(0).getString("id"));
        assertEquals("c", r.get(1).getString("id"));
    }

    @Test
    public void deuxEtablissementsDeMemeUaiDonnentUnSeulDossier() {
        final List<JsonObject> r = DesktopConfigHelper.structuresWithUai(
                Arrays.asList(s("a", "0291104T", null), s("b", " 0291104t ", null)));
        assertEquals(1, r.size());
        assertEquals("a", r.get(0).getString("id"));
    }

    @Test
    public void sansUaiAucunDossierMemeAvecUnNom() {
        assertTrue(DesktopConfigHelper.structuresWithUai(
                Arrays.asList(s("a", null, "Collège Pierre Mendès France"), s("b", "  ", "École"))).isEmpty());
        assertTrue(DesktopConfigHelper.structuresWithUai(Collections.<JsonObject>emptyList()).isEmpty());
        assertTrue(DesktopConfigHelper.structuresWithUai(null).isEmpty());
    }
}
