public class PublicTests {
    public static void run(Check c) {
        c.test("sample", () -> Check.lines("Burger:\n[BBQRanch, BaconCheese, ClassicCheese, JalapenoPopper, MushroomSwiss, TeriyakiPineapple, Western]\nPopular:\nBaconCheese 4\n[Connie, Eren, Mikasa, Sasha]\nClassicCheese 4\n[Armin, Eren, Mikasa, Sasha]", Check.io("Eren ClassicCheese\nMikasa BaconCheese\nEren BaconCheese\nMikasa MushroomSwiss\nArmin BBQRanch\nArmin MushroomSwiss\nJean Western\nMikasa ClassicCheese\nConnie Western\nSasha JalapenoPopper\nArmin ClassicCheese\nSasha ClassicCheese\nConnie BaconCheese\nSasha BaconCheese\nSasha MushroomSwiss\nEren BBQRanch\nSasha Western\nHistoria TeriyakiPineapple\nSasha BBQRanch\nend\n", () -> Solution.main(new String[0]))));
    }
}
