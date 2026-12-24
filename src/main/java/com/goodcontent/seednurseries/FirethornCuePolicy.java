package com.goodcontent.seednurseries;

final class FirethornCuePolicy {
    private FirethornCuePolicy() {}

    static String tooltipKey(String plantId) {
        return "goety:firethorn".equals(plantId)
            ? "item.seed_nurseries.goety_firethorn_seeds.tooltip" : null;
    }
}
