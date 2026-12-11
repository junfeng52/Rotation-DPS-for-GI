package com.github.junfeng52.rotationdpsforgi.model.weapons

import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.AlleyHunter
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.AmosBow
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.AquaSimulacra
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.AstralVulturesCrimsonPlumage
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.BlackcliffWarbow
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.BreezeborneRefrain
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.ChainBreaker
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.Cloudforged
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.CompoundBow
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.CovenantOfFrostAndSnow
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.ElegyForTheEnd
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.EndOfTheLine
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.FadingTwilight
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.FavoniusWarbow
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.FlowerWreathedFeathers
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.GoldenFrostboundOath
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.Hamayumi
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.HuntersBow
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.HuntersPath
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.IbisPiercer
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.JadeVista
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.KingsSquire
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.Messenger
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.MitternachtsWaltz
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.MouunsMoon
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.PolarStar
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.Predator
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.PrototypeCrescent
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.RainbowSerpentsRainBow
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.RangeGauge
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.RavenBow
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.RecurveBow
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.RoyalBow
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.Rust
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.SacrificialBow
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.ScionOfTheBlazingSun
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.SeasonedHuntersBow
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.SequenceOfSolitude
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.SharpshootersOath
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.SilvershowerHeartstrings
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.SkywardHarp
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.Slingshot
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.SnareHook
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.SongOfStillness
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.TheDaybreakChronicles
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.TheFirstGreatMagic
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.TheStringless
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.TheViridescentHunt
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.ThunderingPulse
import com.github.junfeng52.rotationdpsforgi.model.weapons.bow.WindblumeOde
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.AThousandFloatingDreams
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.AngelosHeptades
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.ApprenticesNotes
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.AshGravenDrinkingHorn
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.BalladOfTheBoundlessBlue
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.BlackcliffAgate
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.BlackmarrowLantern
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.CashflowSupervision
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.ClashOfKings
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.CranesEchoingCall
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.DawningFrost
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.DodocoTales
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.EchoesOfTheHeart
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.EmeraldOrb
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.EtherlightSpindlelute
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.EverlastingMoonglow
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.EyeOfPerception
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.FavoniusCodex
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.FlowingPurity
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.Frostbearer
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.FruitOfFulfillment
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.HakushinRing
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.HymnOfTheMaelstrom
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.JadefallsSplendor
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.KagurasVerity
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.LostPrayerToTheSacredWinds
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.MagicGuide
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.MappaMare
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.MemoryOfDust
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.NightweaversLookingGlass
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.NocturnesCurtainCall
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.OathswornEye
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.OtherworldlyStory
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.PocketGrimoire
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.PrototypeAmber
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.ReliquaryOfTruth
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.RingOfYaxche
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.RoyalGrimoire
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.SacrificialFragments
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.SacrificialJade
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.SkywardAtlas
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.SolarPearl
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.StarcallersWatch
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.StarsealedEdict
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.SunnyMorningSleepIn
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.SurfsUp
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.TheWidsith
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.ThrillingTalesOfDragonSlayers
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.TomeOfTheEternalFlow
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.TulaytullahsRemembrance
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.TwinNephrite
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.VividNotions
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.WanderingEvenstar
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.WaveridingWhirl
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.WineAndSong
import com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst.WintersHeavyHeart
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.ATeaspoonOfTranscendence
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.AThousandBlazingSuns
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.Akuoumaru
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.BeaconOfTheReedSea
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.BlackcliffSlasher
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.BladeOfAtonement
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.BloodtaintedGreatsword
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.DebateClub
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.EarthShaker
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.FangOfTheMountainKing
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.FavoniusGreatsword
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.FerrousShadow
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.FlameForgedInsight
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.ForestRegalia
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.ForgedByTheGoldenMelody
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.FruitfulHook
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.GestOfTheMightyWolf
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.KatsuragikiriNagamasa
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.LithicBlade
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.LuxuriousSeaLord
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.MailedFlower
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.MakhairaAquamarine
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.MasterKey
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.OldMercsPal
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.PortablePowerSaw
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.PrototypeArchaic
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.Rainslasher
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.RedhornStonethresher
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.RoyalGreatsword
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.SacrificialGreatsword
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.SerpentSpine
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.SkyriderGreatsword
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.SkywardPride
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.SnowTombedStarsilver
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.SongOfBrokenPines
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.TalkingStick
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.TheBell
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.TheUnforged
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.TidalShadow
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.UltimateOverlordsMegaMagicSword
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.Verdict
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.WasterGreatsword
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.WhiteIronGreatsword
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.Whiteblind
import com.github.junfeng52.rotationdpsforgi.model.weapons.claymore.WolfsGravestone
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.BalladOfTheFjords
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.BeginnersProtector
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.BlackTassel
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.BlackcliffPole
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.BloodsoakedRuins
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.CalamityQueller
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.CrescentPike
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.CrimsonMoonsSemblance
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.Deathmatch
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.DialoguesOfTheDesertSages
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.DisasterAndRemorse
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.DragonsBane
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.DragonspineSpear
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.EngulfingLightning
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.FavoniusLance
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.FootprintOfTheRainbow
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.FracturedHalo
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.Frostbreath
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.Halberd
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.IronPoint
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.KitainCrossSpear
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.LithicSpear
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.LumidouceElegy
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.MissiveWindspear
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.Moonpiercer
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.MountainBracingBolt
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.PrimordialJadeWingedSpear
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.ProspectorsDrill
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.ProspectorsShovel
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.PrototypeStarglitter
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.RightfulReward
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.RoyalSpear
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.SacrificersStaff
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.SkywardSpine
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.SongOfTheVigil
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.StaffOfHoma
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.StaffOfTheScarletSands
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.SymphonistOfScents
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.TamayurateiNoOhanashi
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.TheCatch
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.VortexVanquisher
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.WavebreakersFin
import com.github.junfeng52.rotationdpsforgi.model.weapons.polearm.WhiteTassel
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.Absolution
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.AmenomaKageuchi
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.AquilaFavonia
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.AthameArtis
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.Azurelight
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.BeyondTheChrysalis
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.BlackcliffLongsword
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.CalamityOfEshu
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.CinnabarSpindle
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.CoolSteel
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.DarkIronSword
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.DullBlade
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.Emberwell
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.ExaiphanesBlade
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.FavoniusSword
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.FesteringDesire
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.FilletBlade
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.FinaleOfTheDeep
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.FleuveCendreFerryman
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.FluteOfEzpitzal
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.FreedomSworn
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.HaranGeppakuFutsu
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.HarbingerOfDawn
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.HereticsMoltenBlade
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.IronSting
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.KagotsurubeIsshin
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.KeyOfKhajNisut
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.LightOfFoliarIncision
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.LightbearingMoonshard
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.LionsRoar
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.MistsplitterReforged
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.MoonweaversDawn
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.NewBough
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.PeakPatrolSong
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.PrimordialJadeCutter
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.PrototypeRancour
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.RoyalLongsword
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.SacrificialSword
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.SapwoodBlade
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.SerenitysCall
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.SilverLight
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.SilverSword
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.SkyriderSword
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.SkywardBlade
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.SplendorOfTranquilWaters
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.SturdyBone
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.SummitShaper
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.SwordOfDescension
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.SwordOfNarzissenkreuz
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.TheAlleyFlash
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.TheBlackSword
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.TheDockhandsAssistant
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.TheFlute
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.ToukabouShigure
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.TravelersHandySword
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.UrakuMisugiri
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.WhitelakeFrostfeather
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.WolfFang
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.XiphosMoonlight

class WeaponEntry(val key: String, val name: String, val type: WeaponType, val rarity: Int, val create: () -> Weapon) {
    /** Icono base del arma, para listas y selectores sin tener que crear una instancia cada vez. */
    val iconId: Int by lazy { create().iconId }
}

/** Catálogo con todas las armas (una clase hija de Weapon por arma). */
object WeaponCatalog {
    val all: List<WeaponEntry> = listOf(
        WeaponEntry("ThunderingPulse", "Agitador del Relámpago", WeaponType.Bow, 5) { ThunderingPulse() },
        WeaponEntry("SkywardHarp", "Alas Celestiales", WeaponType.Bow, 5) { SkywardHarp() },
        WeaponEntry("TheDaybreakChronicles", "Albores de la Historia", WeaponType.Bow, 5) { TheDaybreakChronicles() },
        WeaponEntry("AquaSimulacra", "Aqua Simulacra", WeaponType.Bow, 5) { AquaSimulacra() },
        WeaponEntry("AmosBow", "Arco de Amos", WeaponType.Bow, 5) { AmosBow() },
        WeaponEntry("SilvershowerHeartstrings", "Corazón de la Lluvia", WeaponType.Bow, 5) { SilvershowerHeartstrings() },
        WeaponEntry("TheFirstGreatMagic", "El Primer Gran Número de Magia", WeaponType.Bow, 5) { TheFirstGreatMagic() },
        WeaponEntry("ElegyForTheEnd", "Elegía del Fin", WeaponType.Bow, 5) { ElegyForTheEnd() },
        WeaponEntry("PolarStar", "Estrella Invernal", WeaponType.Bow, 5) { PolarStar() },
        WeaponEntry("AstralVulturesCrimsonPlumage", "Pluma Carmesí Buitreastral", WeaponType.Bow, 5) { AstralVulturesCrimsonPlumage() },
        WeaponEntry("GoldenFrostboundOath", "Rama del Juramento Escarchado", WeaponType.Bow, 5) { GoldenFrostboundOath() },
        WeaponEntry("HuntersPath", "Senda de la Cazadora", WeaponType.Bow, 5) { HuntersPath() },
        WeaponEntry("CompoundBow", "Arco Compuesto", WeaponType.Bow, 4) { CompoundBow() },
        WeaponEntry("RoyalBow", "Arco Real", WeaponType.Bow, 4) { RoyalBow() },
        WeaponEntry("FavoniusWarbow", "Arco de Favonius", WeaponType.Bow, 4) { FavoniusWarbow() },
        WeaponEntry("TheViridescentHunt", "Arco de la Cazadora Esmeralda", WeaponType.Bow, 4) { TheViridescentHunt() },
        WeaponEntry("BlackcliffWarbow", "Arco del Peñasco Oscuro", WeaponType.Bow, 4) { BlackcliffWarbow() },
        WeaponEntry("SacrificialBow", "Arco del Sacrificio", WeaponType.Bow, 4) { SacrificialBow() },
        WeaponEntry("SequenceOfSolitude", "Cadencia de la Soledad", WeaponType.Bow, 4) { SequenceOfSolitude() },
        WeaponEntry("AlleyHunter", "Cazador del Callejón", WeaponType.Bow, 4) { AlleyHunter() },
        WeaponEntry("Cloudforged", "Cimentador de Nubes", WeaponType.Bow, 4) { Cloudforged() },
        WeaponEntry("Predator", "Depredador", WeaponType.Bow, 4) { Predator() },
        WeaponEntry("ScionOfTheBlazingSun", "Descendientes del Sol Abrasador", WeaponType.Bow, 4) { ScionOfTheBlazingSun() },
        WeaponEntry("FadingTwilight", "Desvanecimiento del Crepúsculo", WeaponType.Bow, 4) { FadingTwilight() },
        WeaponEntry("BreezeborneRefrain", "Estribillo del Viento", WeaponType.Bow, 4) { BreezeborneRefrain() },
        WeaponEntry("EndOfTheLine", "Fin de las Aguas", WeaponType.Bow, 4) { EndOfTheLine() },
        WeaponEntry("SnareHook", "Gancho Trampero", WeaponType.Bow, 4) { SnareHook() },
        WeaponEntry("Rust", "Herrumbre", WeaponType.Bow, 4) { Rust() },
        WeaponEntry("CovenantOfFrostAndSnow", "Juramento de la Escarcha", WeaponType.Bow, 4) { CovenantOfFrostAndSnow() },
        WeaponEntry("MouunsMoon", "Luna de Mouun", WeaponType.Bow, 4) { MouunsMoon() },
        WeaponEntry("Hamayumi", "Masacrademonios", WeaponType.Bow, 4) { Hamayumi() },
        WeaponEntry("RangeGauge", "Medidor Telemétrico", WeaponType.Bow, 4) { RangeGauge() },
        WeaponEntry("WindblumeOde", "Oda a las Flores de Viento", WeaponType.Bow, 4) { WindblumeOde() },
        WeaponEntry("FlowerWreathedFeathers", "Penacho Engalanado", WeaponType.Bow, 4) { FlowerWreathedFeathers() },
        WeaponEntry("IbisPiercer", "Perforaibis", WeaponType.Bow, 4) { IbisPiercer() },
        WeaponEntry("RainbowSerpentsRainBow", "Pluvioarco de la Serpiente Arcoíris", WeaponType.Bow, 4) { RainbowSerpentsRainBow() },
        WeaponEntry("PrototypeCrescent", "Prototipo Luz de Luna", WeaponType.Bow, 4) { PrototypeCrescent() },
        WeaponEntry("ChainBreaker", "Rompecadenas", WeaponType.Bow, 4) { ChainBreaker() },
        WeaponEntry("SongOfStillness", "Serenata del Sosiego", WeaponType.Bow, 4) { SongOfStillness() },
        WeaponEntry("MitternachtsWaltz", "Vals Nocturno", WeaponType.Bow, 4) { MitternachtsWaltz() },
        WeaponEntry("KingsSquire", "Vasalla del Rey", WeaponType.Bow, 4) { KingsSquire() },
        WeaponEntry("JadeVista", "Visión de Jade", WeaponType.Bow, 4) { JadeVista() },
        WeaponEntry("TheStringless", "Último Acorde", WeaponType.Bow, 4) { TheStringless() },
        WeaponEntry("RecurveBow", "Arco Recurvo", WeaponType.Bow, 3) { RecurveBow() },
        WeaponEntry("RavenBow", "Arco de Cuervo", WeaponType.Bow, 3) { RavenBow() },
        WeaponEntry("SharpshootersOath", "Juramento del Arquero", WeaponType.Bow, 3) { SharpshootersOath() },
        WeaponEntry("Messenger", "Mensajero", WeaponType.Bow, 3) { Messenger() },
        WeaponEntry("Slingshot", "Tirachinas", WeaponType.Bow, 3) { Slingshot() },
        WeaponEntry("SeasonedHuntersBow", "Arco del Cazador Estacional", WeaponType.Bow, 2) { SeasonedHuntersBow() },
        WeaponEntry("HuntersBow", "Arco del Cazador", WeaponType.Bow, 1) { HuntersBow() },
        WeaponEntry("KagurasVerity", "Axioma de la Kagura", WeaponType.Catalyst, 5) { KagurasVerity() },
        WeaponEntry("MemoryOfDust", "Candado Terrenal", WeaponType.Catalyst, 5) { MemoryOfDust() },
        WeaponEntry("JadefallsSplendor", "Centelleo Jadecaído", WeaponType.Catalyst, 5) { JadefallsSplendor() },
        WeaponEntry("StarsealedEdict", "Edicto Selloastral", WeaponType.Catalyst, 5) { StarsealedEdict() },
        WeaponEntry("TomeOfTheEternalFlow", "Escrituras del Fluir Sempiterno", WeaponType.Catalyst, 5) { TomeOfTheEternalFlow() },
        WeaponEntry("NightweaversLookingGlass", "Espejo Tejenoches", WeaponType.Catalyst, 5) { NightweaversLookingGlass() },
        WeaponEntry("AngelosHeptades", "Heptadas de los Ángeles", WeaponType.Catalyst, 5) { AngelosHeptades() },
        WeaponEntry("SunnyMorningSleepIn", "Hibernación Matutina de Año Nuevo", WeaponType.Catalyst, 5) { SunnyMorningSleepIn() },
        WeaponEntry("HymnOfTheMaelstrom", "Himno del Vórtice", WeaponType.Catalyst, 5) { HymnOfTheMaelstrom() },
        WeaponEntry("SurfsUp", "Hora de Surfear", WeaponType.Catalyst, 5) { SurfsUp() },
        WeaponEntry("EverlastingMoonglow", "Luna Inalterable", WeaponType.Catalyst, 5) { EverlastingMoonglow() },
        WeaponEntry("NocturnesCurtainCall", "Nocturno tras el Velo", WeaponType.Catalyst, 5) { NocturnesCurtainCall() },
        WeaponEntry("LostPrayerToTheSacredWinds", "Oración Perdida a los Vientos Sagrados", WeaponType.Catalyst, 5) { LostPrayerToTheSacredWinds() },
        WeaponEntry("SkywardAtlas", "Pergamino Celestial", WeaponType.Catalyst, 5) { SkywardAtlas() },
        WeaponEntry("VividNotions", "Reflexión Iridiscente", WeaponType.Catalyst, 5) { VividNotions() },
        WeaponEntry("ReliquaryOfTruth", "Relicario de la Verdad", WeaponType.Catalyst, 5) { ReliquaryOfTruth() },
        WeaponEntry("TulaytullahsRemembrance", "Reminiscencia de Tulaytulah", WeaponType.Catalyst, 5) { TulaytullahsRemembrance() },
        WeaponEntry("CranesEchoingCall", "Reverberación de la Grulla", WeaponType.Catalyst, 5) { CranesEchoingCall() },
        WeaponEntry("AThousandFloatingDreams", "Sueños de las Mil Noches", WeaponType.Catalyst, 5) { AThousandFloatingDreams() },
        WeaponEntry("CashflowSupervision", "Supervisor Flujoáurico", WeaponType.Catalyst, 5) { CashflowSupervision() },
        WeaponEntry("StarcallersWatch", "Vigía de las Estrellas", WeaponType.Catalyst, 5) { StarcallersWatch() },
        WeaponEntry("HakushinRing", "Anillo de Hakushin", WeaponType.Catalyst, 4) { HakushinRing() },
        WeaponEntry("RingOfYaxche", "Anillo del Yaxché", WeaponType.Catalyst, 4) { RingOfYaxche() },
        WeaponEntry("MappaMare", "Carta Náutica", WeaponType.Catalyst, 4) { MappaMare() },
        WeaponEntry("ClashOfKings", "Choque de Reyes", WeaponType.Catalyst, 4) { ClashOfKings() },
        WeaponEntry("WintersHeavyHeart", "Corazón del Invierno", WeaponType.Catalyst, 4) { WintersHeavyHeart() },
        WeaponEntry("DodocoTales", "Cuentos de Dodoco", WeaponType.Catalyst, 4) { DodocoTales() },
        WeaponEntry("AshGravenDrinkingHorn", "Cuerno Veteazulado", WeaponType.Catalyst, 4) { AshGravenDrinkingHorn() },
        WeaponEntry("FavoniusCodex", "Códice de Favonius", WeaponType.Catalyst, 4) { FavoniusCodex() },
        WeaponEntry("EchoesOfTheHeart", "Eco del Corazón", WeaponType.Catalyst, 4) { EchoesOfTheHeart() },
        WeaponEntry("DawningFrost", "Escarcha del Albor", WeaponType.Catalyst, 4) { DawningFrost() },
        WeaponEntry("WanderingEvenstar", "Estrella Errabunda", WeaponType.Catalyst, 4) { WanderingEvenstar() },
        WeaponEntry("FlowingPurity", "Fluencia Impoluta", WeaponType.Catalyst, 4) { FlowingPurity() },
        WeaponEntry("FruitOfFulfillment", "Fruto de la Culminación", WeaponType.Catalyst, 4) { FruitOfFulfillment() },
        WeaponEntry("Frostbearer", "Frío Eterno", WeaponType.Catalyst, 4) { Frostbearer() },
        WeaponEntry("RoyalGrimoire", "Grimorio Real", WeaponType.Catalyst, 4) { RoyalGrimoire() },
        WeaponEntry("SacrificialJade", "Jade Sacrificial", WeaponType.Catalyst, 4) { SacrificialJade() },
        WeaponEntry("EtherlightSpindlelute", "Laúd de la Luz Celestial", WeaponType.Catalyst, 4) { EtherlightSpindlelute() },
        WeaponEntry("BlackmarrowLantern", "Lámpara Medulaoscura", WeaponType.Catalyst, 4) { BlackmarrowLantern() },
        WeaponEntry("SacrificialFragments", "Memorias de Sacrificios", WeaponType.Catalyst, 4) { SacrificialFragments() },
        WeaponEntry("BalladOfTheBoundlessBlue", "Oda al Vasto Azul", WeaponType.Catalyst, 4) { BalladOfTheBoundlessBlue() },
        WeaponEntry("EyeOfPerception", "Ojo de la Perspicacia", WeaponType.Catalyst, 4) { EyeOfPerception() },
        WeaponEntry("OathswornEye", "Ojo del Juramento", WeaponType.Catalyst, 4) { OathswornEye() },
        WeaponEntry("SolarPearl", "Perla Solar", WeaponType.Catalyst, 4) { SolarPearl() },
        WeaponEntry("PrototypeAmber", "Prototipo Ámbar", WeaponType.Catalyst, 4) { PrototypeAmber() },
        WeaponEntry("TheWidsith", "Sinfonía de los Merodeadores", WeaponType.Catalyst, 4) { TheWidsith() },
        WeaponEntry("WineAndSong", "Vino y Poesía", WeaponType.Catalyst, 4) { WineAndSong() },
        WeaponEntry("WaveridingWhirl", "Volver de las Olas", WeaponType.Catalyst, 4) { WaveridingWhirl() },
        WeaponEntry("BlackcliffAgate", "Ágata del Peñasco Oscuro", WeaponType.Catalyst, 4) { BlackcliffAgate() },
        WeaponEntry("ThrillingTalesOfDragonSlayers", "Cuentos de Cazadores de Dragones", WeaponType.Catalyst, 3) { ThrillingTalesOfDragonSlayers() },
        WeaponEntry("MagicGuide", "Guía Mágica", WeaponType.Catalyst, 3) { MagicGuide() },
        WeaponEntry("OtherworldlyStory", "Historias de Otros Mundos", WeaponType.Catalyst, 3) { OtherworldlyStory() },
        WeaponEntry("TwinNephrite", "Nefrita Gemela", WeaponType.Catalyst, 3) { TwinNephrite() },
        WeaponEntry("EmeraldOrb", "Orbe Esmeralda", WeaponType.Catalyst, 3) { EmeraldOrb() },
        WeaponEntry("PocketGrimoire", "Grimorio de Bolsillo", WeaponType.Catalyst, 2) { PocketGrimoire() },
        WeaponEntry("ApprenticesNotes", "Apuntes del Aprendiz", WeaponType.Catalyst, 1) { ApprenticesNotes() },
        WeaponEntry("GestOfTheMightyWolf", "Cantar de Gesta del Lobo", WeaponType.Claymore, 5) { GestOfTheMightyWolf() },
        WeaponEntry("FangOfTheMountainKing", "Colmillo del Rey de la Montaña", WeaponType.Claymore, 5) { FangOfTheMountainKing() },
        WeaponEntry("BeaconOfTheReedSea", "Emblema del Mar de Juncos", WeaponType.Claymore, 5) { BeaconOfTheReedSea() },
        WeaponEntry("TheUnforged", "Espada de la Desidia", WeaponType.Claymore, 5) { TheUnforged() },
        WeaponEntry("RedhornStonethresher", "Espadón Cornirrojo", WeaponType.Claymore, 5) { RedhornStonethresher() },
        WeaponEntry("ATeaspoonOfTranscendence", "Llave de la Trascendencia", WeaponType.Claymore, 5) { ATeaspoonOfTranscendence() },
        WeaponEntry("WolfsGravestone", "Lápida del Lobo", WeaponType.Claymore, 5) { WolfsGravestone() },
        WeaponEntry("AThousandBlazingSuns", "Mil Soles Abrasadores", WeaponType.Claymore, 5) { AThousandBlazingSuns() },
        WeaponEntry("SongOfBrokenPines", "Oda de los Pinos", WeaponType.Claymore, 5) { SongOfBrokenPines() },
        WeaponEntry("SkywardPride", "Orgullo Celestial", WeaponType.Claymore, 5) { SkywardPride() },
        WeaponEntry("Verdict", "Sentenciadora", WeaponType.Claymore, 5) { Verdict() },
        WeaponEntry("SnowTombedStarsilver", "Argento Estelar de las Nieves", WeaponType.Claymore, 4) { SnowTombedStarsilver() },
        WeaponEntry("KatsuragikiriNagamasa", "Asesinato de Katsuragi", WeaponType.Claymore, 4) { KatsuragikiriNagamasa() },
        WeaponEntry("LithicBlade", "Espada Lítica", WeaponType.Claymore, 4) { LithicBlade() },
        WeaponEntry("ForestRegalia", "Espada Real del Bosque", WeaponType.Claymore, 4) { ForestRegalia() },
        WeaponEntry("TheBell", "Espada del Tiempo", WeaponType.Claymore, 4) { TheBell() },
        WeaponEntry("MailedFlower", "Fierro Floriorlado", WeaponType.Claymore, 4) { MailedFlower() },
        WeaponEntry("FruitfulHook", "Gancho del Triunfo", WeaponType.Claymore, 4) { FruitfulHook() },
        WeaponEntry("TalkingStick", "Garrote del Diálogo", WeaponType.Claymore, 4) { TalkingStick() },
        WeaponEntry("RoyalGreatsword", "Gran Espada Real", WeaponType.Claymore, 4) { RoyalGreatsword() },
        WeaponEntry("FavoniusGreatsword", "Gran Espada de Favonius", WeaponType.Claymore, 4) { FavoniusGreatsword() },
        WeaponEntry("SacrificialGreatsword", "Gran Espada de Sacrificio", WeaponType.Claymore, 4) { SacrificialGreatsword() },
        WeaponEntry("BlackcliffSlasher", "Gran Hoja del Peñasco Oscuro", WeaponType.Claymore, 4) { BlackcliffSlasher() },
        WeaponEntry("MasterKey", "Llave Maestra", WeaponType.Claymore, 4) { MasterKey() },
        WeaponEntry("PortablePowerSaw", "Motosierra Transportable", WeaponType.Claymore, 4) { PortablePowerSaw() },
        WeaponEntry("MakhairaAquamarine", "Májaira Aguamarina", WeaponType.Claymore, 4) { MakhairaAquamarine() },
        WeaponEntry("SerpentSpine", "Médula de la Serpiente Marina", WeaponType.Claymore, 4) { SerpentSpine() },
        WeaponEntry("PrototypeArchaic", "Prototipo Arcaico", WeaponType.Claymore, 4) { PrototypeArchaic() },
        WeaponEntry("LuxuriousSeaLord", "Rey de los Mares", WeaponType.Claymore, 4) { LuxuriousSeaLord() },
        WeaponEntry("Akuoumaru", "Rey del Mal", WeaponType.Claymore, 4) { Akuoumaru() },
        WeaponEntry("FlameForgedInsight", "Sabiduría Fraguada", WeaponType.Claymore, 4) { FlameForgedInsight() },
        WeaponEntry("Rainslasher", "Segadora de la Lluvia", WeaponType.Claymore, 4) { Rainslasher() },
        WeaponEntry("Whiteblind", "Sombra Blanca", WeaponType.Claymore, 4) { Whiteblind() },
        WeaponEntry("TidalShadow", "Sombra de la Marea", WeaponType.Claymore, 4) { TidalShadow() },
        WeaponEntry("ForgedByTheGoldenMelody", "Sombra de la Melodía Dorada", WeaponType.Claymore, 4) { ForgedByTheGoldenMelody() },
        WeaponEntry("UltimateOverlordsMegaMagicSword", "Superespada Mágica Suprema", WeaponType.Claymore, 4) { UltimateOverlordsMegaMagicSword() },
        WeaponEntry("BladeOfAtonement", "Tajo Redentor", WeaponType.Claymore, 4) { BladeOfAtonement() },
        WeaponEntry("EarthShaker", "Terragitador", WeaponType.Claymore, 4) { EarthShaker() },
        WeaponEntry("WhiteIronGreatsword", "Espada de Hierro Blanco", WeaponType.Claymore, 3) { WhiteIronGreatsword() },
        WeaponEntry("DebateClub", "Garrote del Debate", WeaponType.Claymore, 3) { DebateClub() },
        WeaponEntry("BloodtaintedGreatsword", "Gran Espada Sangrienta", WeaponType.Claymore, 3) { BloodtaintedGreatsword() },
        WeaponEntry("SkyriderGreatsword", "Gran Espada Surcacielos", WeaponType.Claymore, 3) { SkyriderGreatsword() },
        WeaponEntry("FerrousShadow", "Sombra Férrea", WeaponType.Claymore, 3) { FerrousShadow() },
        WeaponEntry("OldMercsPal", "Espada del Mercenario", WeaponType.Claymore, 2) { OldMercsPal() },
        WeaponEntry("WasterGreatsword", "Gran Espada del Guerrero", WeaponType.Claymore, 1) { WasterGreatsword() },
        WeaponEntry("StaffOfHoma", "Báculo de Homa", WeaponType.Polearm, 5) { StaffOfHoma() },
        WeaponEntry("StaffOfTheScarletSands", "Báculo de las Arenas Escarlatas", WeaponType.Polearm, 5) { StaffOfTheScarletSands() },
        WeaponEntry("DisasterAndRemorse", "Desastre y Arrepentimiento", WeaponType.Polearm, 5) { DisasterAndRemorse() },
        WeaponEntry("LumidouceElegy", "Elegía Lumidulce", WeaponType.Polearm, 5) { LumidouceElegy() },
        WeaponEntry("PrimordialJadeWingedSpear", "Halcón de Jade", WeaponType.Polearm, 5) { PrimordialJadeWingedSpear() },
        WeaponEntry("FracturedHalo", "Halo Fracturado", WeaponType.Polearm, 5) { FracturedHalo() },
        WeaponEntry("VortexVanquisher", "Lanza Perforanubes", WeaponType.Polearm, 5) { VortexVanquisher() },
        WeaponEntry("EngulfingLightning", "Luz del Segador", WeaponType.Polearm, 5) { EngulfingLightning() },
        WeaponEntry("CalamityQueller", "Pacificadora del Desastre", WeaponType.Polearm, 5) { CalamityQueller() },
        WeaponEntry("SkywardSpine", "Púa Celestial", WeaponType.Polearm, 5) { SkywardSpine() },
        WeaponEntry("BloodsoakedRuins", "Ruinas Ensangrentadas", WeaponType.Polearm, 5) { BloodsoakedRuins() },
        WeaponEntry("CrimsonMoonsSemblance", "Semblante de la Luna Carmesí", WeaponType.Polearm, 5) { CrimsonMoonsSemblance() },
        WeaponEntry("SymphonistOfScents", "Sinfonista de Aromas", WeaponType.Polearm, 5) { SymphonistOfScents() },
        WeaponEntry("MissiveWindspear", "Alabarda del Viento Epistolar", WeaponType.Polearm, 4) { MissiveWindspear() },
        WeaponEntry("WavebreakersFin", "Aleta Cortaolas", WeaponType.Polearm, 4) { WavebreakersFin() },
        WeaponEntry("ProspectorsShovel", "Azada Excavatesoros", WeaponType.Polearm, 4) { ProspectorsShovel() },
        WeaponEntry("SongOfTheVigil", "Balada de la Custodia", WeaponType.Polearm, 4) { SongOfTheVigil() },
        WeaponEntry("BalladOfTheFjords", "Balada de los Fiordos", WeaponType.Polearm, 4) { BalladOfTheFjords() },
        WeaponEntry("SacrificersStaff", "Báculo Rutilante de la Sacerdotisa", WeaponType.Polearm, 4) { SacrificersStaff() },
        WeaponEntry("TamayurateiNoOhanashi", "Charla en el Pabellón", WeaponType.Polearm, 4) { TamayurateiNoOhanashi() },
        WeaponEntry("KitainCrossSpear", "Cruz de Kitain", WeaponType.Polearm, 4) { KitainCrossSpear() },
        WeaponEntry("DialoguesOfTheDesertSages", "Discusión de los Sabios del Desierto", WeaponType.Polearm, 4) { DialoguesOfTheDesertSages() },
        WeaponEntry("FootprintOfTheRainbow", "Estela Iridiscente", WeaponType.Polearm, 4) { FootprintOfTheRainbow() },
        WeaponEntry("Frostbreath", "Hálito Glacial", WeaponType.Polearm, 4) { Frostbreath() },
        WeaponEntry("TheCatch", "La Captura", WeaponType.Polearm, 4) { TheCatch() },
        WeaponEntry("LithicSpear", "Lanza Lítica", WeaponType.Polearm, 4) { LithicSpear() },
        WeaponEntry("RoyalSpear", "Lanza de Caza Real", WeaponType.Polearm, 4) { RoyalSpear() },
        WeaponEntry("DragonspineSpear", "Lanza de Espinadragón", WeaponType.Polearm, 4) { DragonspineSpear() },
        WeaponEntry("FavoniusLance", "Lanza de Favonius", WeaponType.Polearm, 4) { FavoniusLance() },
        WeaponEntry("Deathmatch", "Lanza del Duelo", WeaponType.Polearm, 4) { Deathmatch() },
        WeaponEntry("BlackcliffPole", "Lanza del Peñasco Oscuro", WeaponType.Polearm, 4) { BlackcliffPole() },
        WeaponEntry("DragonsBane", "Perdición del Dragón", WeaponType.Polearm, 4) { DragonsBane() },
        WeaponEntry("Moonpiercer", "Perforalunas", WeaponType.Polearm, 4) { Moonpiercer() },
        WeaponEntry("CrescentPike", "Pica Luna Creciente", WeaponType.Polearm, 4) { CrescentPike() },
        WeaponEntry("PrototypeStarglitter", "Prototipo Estelar", WeaponType.Polearm, 4) { PrototypeStarglitter() },
        WeaponEntry("MountainBracingBolt", "Púa Sustentamontañas", WeaponType.Polearm, 4) { MountainBracingBolt() },
        WeaponEntry("RightfulReward", "Retribución de la Justicia", WeaponType.Polearm, 4) { RightfulReward() },
        WeaponEntry("ProspectorsDrill", "Taladradora de Prospección", WeaponType.Polearm, 4) { ProspectorsDrill() },
        WeaponEntry("Halberd", "Alabarda", WeaponType.Polearm, 3) { Halberd() },
        WeaponEntry("WhiteTassel", "Borla Blanca", WeaponType.Polearm, 3) { WhiteTassel() },
        WeaponEntry("BlackTassel", "Borla Negra", WeaponType.Polearm, 3) { BlackTassel() },
        WeaponEntry("IronPoint", "Punta de Hierro", WeaponType.Polearm, 2) { IronPoint() },
        WeaponEntry("BeginnersProtector", "Lanza del Principiante", WeaponType.Polearm, 1) { BeginnersProtector() },
        WeaponEntry("BeyondTheChrysalis", "Allende la Crisálida", WeaponType.Sword, 5) { BeyondTheChrysalis() },
        WeaponEntry("AquilaFavonia", "Aquila Favonia", WeaponType.Sword, 5) { AquilaFavonia() },
        WeaponEntry("AthameArtis", "Athame Artis", WeaponType.Sword, 5) { AthameArtis() },
        WeaponEntry("LightOfFoliarIncision", "Clorofilo Refulgente", WeaponType.Sword, 5) { LightOfFoliarIncision() },
        WeaponEntry("PrimordialJadeCutter", "Cortador de Jade Primordial", WeaponType.Sword, 5) { PrimordialJadeCutter() },
        WeaponEntry("UrakuMisugiri", "Cortatelones de Urakusai", WeaponType.Sword, 5) { UrakuMisugiri() },
        WeaponEntry("Absolution", "Expiadora", WeaponType.Sword, 5) { Absolution() },
        WeaponEntry("Azurelight", "Fulgor Cerúleo", WeaponType.Sword, 5) { Azurelight() },
        WeaponEntry("SplendorOfTranquilWaters", "Fulgor de las Aguas Calmas", WeaponType.Sword, 5) { SplendorOfTranquilWaters() },
        WeaponEntry("PeakPatrolSong", "Himno de las Cumbres", WeaponType.Sword, 5) { PeakPatrolSong() },
        WeaponEntry("SkywardBlade", "Hoja Afilada Celestial", WeaponType.Sword, 5) { SkywardBlade() },
        WeaponEntry("ExaiphanesBlade", "Hoja de Exáifanes", WeaponType.Sword, 5) { ExaiphanesBlade() },
        WeaponEntry("FreedomSworn", "Juramento por la Libertad", WeaponType.Sword, 5) { FreedomSworn() },
        WeaponEntry("KeyOfKhajNisut", "Llave de la Coronación", WeaponType.Sword, 5) { KeyOfKhajNisut() },
        WeaponEntry("HaranGeppakuFutsu", "Luna Ondulante de Futsu", WeaponType.Sword, 5) { HaranGeppakuFutsu() },
        WeaponEntry("WhitelakeFrostfeather", "Pluma Invernal Lagoblanco", WeaponType.Sword, 5) { WhitelakeFrostfeather() },
        WeaponEntry("MistsplitterReforged", "Reflejo de las Tinieblas", WeaponType.Sword, 5) { MistsplitterReforged() },
        WeaponEntry("LightbearingMoonshard", "Refulgencia de la Luna", WeaponType.Sword, 5) { LightbearingMoonshard() },
        WeaponEntry("SummitShaper", "Rompemontañas", WeaponType.Sword, 5) { SummitShaper() },
        WeaponEntry("MoonweaversDawn", "Alba de la Tejelunas", WeaponType.Sword, 4) { MoonweaversDawn() },
        WeaponEntry("CalamityOfEshu", "Calamidad de Eshu", WeaponType.Sword, 4) { CalamityOfEshu() },
        WeaponEntry("WolfFang", "Colmillo Lupino", WeaponType.Sword, 4) { WolfFang() },
        WeaponEntry("FesteringDesire", "Deseo Ponzoñoso", WeaponType.Sword, 4) { FesteringDesire() },
        WeaponEntry("TheAlleyFlash", "Destello en la Oscuridad", WeaponType.Sword, 4) { TheAlleyFlash() },
        WeaponEntry("ToukabouShigure", "Diluvio Florífero", WeaponType.Sword, 4) { ToukabouShigure() },
        WeaponEntry("AmenomaKageuchi", "Espada Amenoma Gemela", WeaponType.Sword, 4) { AmenomaKageuchi() },
        WeaponEntry("SwordOfNarzissenkreuz", "Espada Cruz de los Narcisos", WeaponType.Sword, 4) { SwordOfNarzissenkreuz() },
        WeaponEntry("BlackcliffLongsword", "Espada Larga del Peñasco Oscuro", WeaponType.Sword, 4) { BlackcliffLongsword() },
        WeaponEntry("TheBlackSword", "Espada Negra", WeaponType.Sword, 4) { TheBlackSword() },
        WeaponEntry("RoyalLongsword", "Espada Real Larga", WeaponType.Sword, 4) { RoyalLongsword() },
        WeaponEntry("FavoniusSword", "Espada de Favonius", WeaponType.Sword, 4) { FavoniusSword() },
        WeaponEntry("SapwoodBlade", "Espada de Madera", WeaponType.Sword, 4) { SapwoodBlade() },
        WeaponEntry("SacrificialSword", "Espada de Sacrificio", WeaponType.Sword, 4) { SacrificialSword() },
        WeaponEntry("SwordOfDescension", "Espada del Descenso", WeaponType.Sword, 4) { SwordOfDescension() },
        WeaponEntry("IronSting", "Espina de Hierro", WeaponType.Sword, 4) { IronSting() },
        WeaponEntry("HereticsMoltenBlade", "Filo de la Caza de los Herejes", WeaponType.Sword, 4) { HereticsMoltenBlade() },
        WeaponEntry("TheFlute", "Flauta", WeaponType.Sword, 4) { TheFlute() },
        WeaponEntry("FluteOfEzpitzal", "Flauta de Ezpitzal", WeaponType.Sword, 4) { FluteOfEzpitzal() },
        WeaponEntry("Emberwell", "Fuente de Ignición", WeaponType.Sword, 4) { Emberwell() },
        WeaponEntry("SturdyBone", "Hueso Recio", WeaponType.Sword, 4) { SturdyBone() },
        WeaponEntry("CinnabarSpindle", "Huso de Cinabrio", WeaponType.Sword, 4) { CinnabarSpindle() },
        WeaponEntry("KagotsurubeIsshin", "Kagotsurube Isshin", WeaponType.Sword, 4) { KagotsurubeIsshin() },
        WeaponEntry("XiphosMoonlight", "Luz Lunar de Xifos", WeaponType.Sword, 4) { XiphosMoonlight() },
        WeaponEntry("SilverLight", "Luz Plateada", WeaponType.Sword, 4) { SilverLight() },
        WeaponEntry("NewBough", "Nueva Rama", WeaponType.Sword, 4) { NewBough() },
        WeaponEntry("PrototypeRancour", "Prototipo Rencor", WeaponType.Sword, 4) { PrototypeRancour() },
        WeaponEntry("LionsRoar", "Rugido del León", WeaponType.Sword, 4) { LionsRoar() },
        WeaponEntry("FinaleOfTheDeep", "Réquiem Abisal", WeaponType.Sword, 4) { FinaleOfTheDeep() },
        WeaponEntry("TheDockhandsAssistant", "Sable de la Dársena", WeaponType.Sword, 4) { TheDockhandsAssistant() },
        WeaponEntry("SerenitysCall", "Silbido Melifluo", WeaponType.Sword, 4) { SerenitysCall() },
        WeaponEntry("FleuveCendreFerryman", "Vado del Río Ceniciento", WeaponType.Sword, 4) { FleuveCendreFerryman() },
        WeaponEntry("SkyriderSword", "Espada Surcacielos", WeaponType.Sword, 3) { SkyriderSword() },
        WeaponEntry("DarkIronSword", "Espada de Hierro Oscuro", WeaponType.Sword, 3) { DarkIronSword() },
        WeaponEntry("HarbingerOfDawn", "Espada del Alba", WeaponType.Sword, 3) { HarbingerOfDawn() },
        WeaponEntry("TravelersHandySword", "Espada del Viajero", WeaponType.Sword, 3) { TravelersHandySword() },
        WeaponEntry("CoolSteel", "Hoja Fría", WeaponType.Sword, 3) { CoolSteel() },
        WeaponEntry("FilletBlade", "Hoja de Filetear", WeaponType.Sword, 3) { FilletBlade() },
        WeaponEntry("SilverSword", "Espada Plateada", WeaponType.Sword, 2) { SilverSword() },
        WeaponEntry("DullBlade", "Hoja Desafilada", WeaponType.Sword, 1) { DullBlade() }
    )

    fun ofType(type: WeaponType): List<WeaponEntry> = all.filter { it.type == type }

    fun byKey(key: String): WeaponEntry? = all.firstOrNull { it.key == key }

    /** Arma de 1 estrella de cada tipo: la inicial de todo personaje. */
    fun default(type: WeaponType): Weapon = when (type) {
        WeaponType.Sword -> byKey("DullBlade")
        WeaponType.Claymore -> byKey("WasterGreatsword")
        WeaponType.Catalyst -> byKey("ApprenticesNotes")
        WeaponType.Bow -> byKey("HuntersBow")
        WeaponType.Polearm -> byKey("BeginnersProtector")
    }!!.create()
}
