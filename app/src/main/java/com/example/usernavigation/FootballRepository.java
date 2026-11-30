package com.example.usernavigation;

import java.util.ArrayList;
import java.util.List;

public class FootballRepository {
    private static List<FootballItem> items = new ArrayList<>();

    static {
        // Klubi (Category 0)
        items.add(new FootballItem(1, "NK Maribor", 0, 1960, "Najtrofejnejši slovenski nogometni klub iz Ljudskega vrta.", true));
        items.add(new FootballItem(2, "NK Olimpija Ljubljana", 0, 1911, "Klub iz prestolnice, ki domuje v Stožicah.", false));
        items.add(new FootballItem(3, "NK Celje", 0, 1919, "Klub iz knežjega mesta z bogato zgodovino.", false));
        items.add(new FootballItem(4, "FC Koper", 0, 1920, "Primorski ponos s stadiona Bonifika.", false));
        items.add(new FootballItem(5, "NŠ Mura", 0, 1924, "Ponos Prekmurja iz Fazanerije.", true));

        // Igralci (Category 1)
        items.add(new FootballItem(6, "Jan Oblak", 1, 1993, "Vratar Atletica iz Madrida in kapetan slovenske reprezentance.", true));
        items.add(new FootballItem(7, "Benjamin Šeško", 1, 2003, "Napadalec RB Leipziga in slovenski supertalent.", true));
        items.add(new FootballItem(8, "Josip Iličić", 1, 1988, "Mojster nogometne igre in čarodej z žogo.", false));
        items.add(new FootballItem(9, "Samir Handanović", 1, 1984, "Legendarni vratar Interja in slovenske izbrane vrste.", false));
        items.add(new FootballItem(10, "Zlatko Zahović", 1, 1971, "Najboljši strelec v zgodovini slovenske reprezentance.", false));

        // Stadioni (Category 2)
        items.add(new FootballItem(11, "Stadion Stožice", 2, 2010, "Največji nogometni stadion v Sloveniji, dom Olimpije.", false));
        items.add(new FootballItem(12, "Stadion Ljudski vrt", 2, 1952, "Kultni dom NK Maribor z mogočno tribuno.", true));
        items.add(new FootballItem(13, "Stadion Bonifika", 2, 2010, "Sodoben športni kompleks v Kopru.", false));
        items.add(new FootballItem(14, "Mestni stadion Z'dežele", 2, 2003, "Sodoben dom nogometašev Celja.", false));
        items.add(new FootballItem(15, "Stadion Fazanerija", 2, 1936, "Legendarno prizorišče v Murski Soboti.", false));
    }

    public static List<FootballItem> getItems(int category) {
        List<FootballItem> filtered = new ArrayList<>();
        for (FootballItem item : items) {
            if (item.getCategory() == category) {
                filtered.add(item);
            }
        }
        return filtered;
    }

    public static List<FootballItem> getAllItems() {
        return items;
    }

    public static void toggleFavorite(int id) {
        for (FootballItem item : items) {
            if (item.getId() == id) {
                item.setFavorite(!item.isFavorite());
                break;
            }
        }
    }
}
