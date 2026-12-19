package com.google.android.libraries.places.internal;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzfs {

    @Nullable
    private zza[] addressComponents;

    @Nullable
    private String businessStatus;

    @Nullable
    private Boolean curbsidePickup;

    @Nullable
    private zzc currentOpeningHours;

    @Nullable
    private Boolean delivery;

    @Nullable
    private Boolean dineIn;

    @Nullable
    private String formattedAddress;

    @Nullable
    private zzb geometry;

    @Nullable
    private String icon;

    @Nullable
    private String iconBackgroundColor;

    @Nullable
    private String iconMaskBaseUri;

    @Nullable
    private String internationalPhoneNumber;

    @Nullable
    private String name;

    @Nullable
    private zzc openingHours;

    @Nullable
    private zzd[] photos;

    @Nullable
    private String placeId;

    @Nullable
    private zze plusCode;

    @Nullable
    private Integer priceLevel;

    @Nullable
    private Double rating;

    @Nullable
    private Boolean reservable;

    @Nullable
    private zzc[] secondaryOpeningHours;

    @Nullable
    private Boolean servesBeer;

    @Nullable
    private Boolean servesBreakfast;

    @Nullable
    private Boolean servesBrunch;

    @Nullable
    private Boolean servesDinner;

    @Nullable
    private Boolean servesLunch;

    @Nullable
    private Boolean servesVegetarianFood;

    @Nullable
    private Boolean servesWine;

    @Nullable
    private Boolean takeout;

    @Nullable
    private String[] types;

    @Nullable
    private Integer userRatingsTotal;

    @Nullable
    private Integer utcOffset;

    @Nullable
    private String website;

    @Nullable
    private Boolean wheelchairAccessibleEntrance;

    class zza {

        @Nullable
        private String longName;

        @Nullable
        private String shortName;

        @Nullable
        private String[] types;

        zza() {
        }

        @Nullable
        final zzjq zza() {
            String[] r0 = this.types;
            if (r0 != null) goto L5;
            return null;
        L5:
            return zzjq.zzk(r0);
        }

        @Nullable
        final String zzb() {
            return this.longName;
        }

        @Nullable
        final String zzc() {
            return this.shortName;
        }
    }

    class zzb {

        @Nullable
        private zza location;

        @Nullable
        private C0357zzb viewport;

        class zza {

            @Nullable
            private Double lat;

            @Nullable
            private Double lng;

            zza() {
            }

            @Nullable
            final Double zza() {
                return this.lat;
            }

            @Nullable
            final Double zzb() {
                return this.lng;
            }
        }

        /* JADX INFO: renamed from: com.google.android.libraries.places.internal.zzfs$zzb$zzb, reason: collision with other inner class name */
        class C0357zzb {

            @Nullable
            private zza northeast;

            @Nullable
            private zza southwest;

            C0357zzb() {
            }

            @Nullable
            final zza zza() {
                return this.northeast;
            }

            @Nullable
            final zza zzb() {
                return this.southwest;
            }
        }

        zzb() {
        }

        @Nullable
        final zza zza() {
            return this.location;
        }

        @Nullable
        final C0357zzb zzb() {
            return this.viewport;
        }
    }

    class zzc {

        @Nullable
        private zza[] periods;

        @Nullable
        private zzb[] specialDays;

        @Nullable
        private String type;

        @Nullable
        private String[] weekdayText;

        class zza {

            @Nullable
            private C0358zzc close;

            @Nullable
            private C0358zzc open;

            zza() {
            }

            @Nullable
            final C0358zzc zza() {
                return this.close;
            }

            @Nullable
            final C0358zzc zzb() {
                return this.open;
            }
        }

        class zzb {

            @Nullable
            private String date;

            @Nullable
            private Boolean exceptionalHours;

            zzb() {
            }

            @Nullable
            final Boolean zza() {
                return this.exceptionalHours;
            }

            @Nullable
            final String zzb() {
                return this.date;
            }
        }

        /* JADX INFO: renamed from: com.google.android.libraries.places.internal.zzfs$zzc$zzc, reason: collision with other inner class name */
        class C0358zzc {

            @Nullable
            private String date;

            @Nullable
            private Integer day;

            @Nullable
            private String time;

            @Nullable
            private Boolean truncated;

            C0358zzc() {
            }

            @Nullable
            final Boolean zza() {
                return this.truncated;
            }

            @Nullable
            final Integer zzb() {
                return this.day;
            }

            @Nullable
            final String zzc() {
                return this.date;
            }

            @Nullable
            final String zzd() {
                return this.time;
            }
        }

        zzc() {
        }

        @Nullable
        final zzjq zza() {
            zza[] r0 = this.periods;
            if (r0 != null) goto L5;
            return null;
        L5:
            return zzjq.zzk(r0);
        }

        @Nullable
        final zzjq zzb() {
            zzb[] r0 = this.specialDays;
            if (r0 != null) goto L5;
            return null;
        L5:
            return zzjq.zzk(r0);
        }

        @Nullable
        final zzjq zzc() {
            String[] r0 = this.weekdayText;
            if (r0 != null) goto L5;
            return null;
        L5:
            return zzjq.zzk(r0);
        }

        @Nullable
        final String zzd() {
            return this.type;
        }
    }

    class zzd {

        @Nullable
        private Integer height;

        @Nullable
        private String[] htmlAttributions;

        @Nullable
        private String photoReference;

        @Nullable
        private Integer width;

        zzd() {
        }

        @Nullable
        final zzjq zza() {
            String[] r0 = this.htmlAttributions;
            if (r0 != null) goto L5;
            return null;
        L5:
            return zzjq.zzk(r0);
        }

        @Nullable
        final Integer zzb() {
            return this.height;
        }

        @Nullable
        final Integer zzc() {
            return this.width;
        }

        @Nullable
        final String zzd() {
            return this.photoReference;
        }
    }

    class zze {

        @Nullable
        private String compoundCode;

        @Nullable
        private String globalCode;

        zze() {
        }

        @Nullable
        final String zza() {
            return this.compoundCode;
        }

        @Nullable
        final String zzb() {
            return this.globalCode;
        }
    }

    zzfs() {
    }

    @Nullable
    final String zzA() {
        return this.iconBackgroundColor;
    }

    @Nullable
    final String zzB() {
        return this.iconMaskBaseUri;
    }

    @Nullable
    final String zzC() {
        return this.internationalPhoneNumber;
    }

    @Nullable
    final String zzD() {
        return this.name;
    }

    @Nullable
    final String zzE() {
        return this.placeId;
    }

    @Nullable
    final String zzF() {
        return this.website;
    }

    @Nullable
    final zzb zza() {
        return this.geometry;
    }

    @Nullable
    final zzc zzb() {
        return this.currentOpeningHours;
    }

    @Nullable
    final zzc zzc() {
        return this.openingHours;
    }

    @Nullable
    final zze zzd() {
        return this.plusCode;
    }

    @Nullable
    final zzjq zze() {
        zza[] r0 = this.addressComponents;
        if (r0 != null) goto L5;
        return null;
    L5:
        return zzjq.zzk(r0);
    }

    @Nullable
    final zzjq zzf() {
        zzd[] r0 = this.photos;
        if (r0 != null) goto L5;
        return null;
    L5:
        return zzjq.zzk(r0);
    }

    @Nullable
    final zzjq zzg() {
        zzc[] r0 = this.secondaryOpeningHours;
        if (r0 != null) goto L5;
        return null;
    L5:
        return zzjq.zzk(r0);
    }

    @Nullable
    final zzjq zzh() {
        String[] r0 = this.types;
        if (r0 != null) goto L5;
        return null;
    L5:
        return zzjq.zzk(r0);
    }

    @Nullable
    final Boolean zzi() {
        return this.curbsidePickup;
    }

    @Nullable
    final Boolean zzj() {
        return this.delivery;
    }

    @Nullable
    final Boolean zzk() {
        return this.dineIn;
    }

    @Nullable
    final Boolean zzl() {
        return this.reservable;
    }

    @Nullable
    final Boolean zzm() {
        return this.servesBeer;
    }

    @Nullable
    final Boolean zzn() {
        return this.servesBreakfast;
    }

    @Nullable
    final Boolean zzo() {
        return this.servesDinner;
    }

    @Nullable
    final Boolean zzp() {
        return this.servesLunch;
    }

    @Nullable
    final Boolean zzq() {
        return this.servesVegetarianFood;
    }

    @Nullable
    final Boolean zzr() {
        return this.servesWine;
    }

    @Nullable
    final Boolean zzs() {
        return this.takeout;
    }

    @Nullable
    final Boolean zzt() {
        return this.wheelchairAccessibleEntrance;
    }

    @Nullable
    final Double zzu() {
        return this.rating;
    }

    @Nullable
    final Integer zzv() {
        return this.priceLevel;
    }

    @Nullable
    final Integer zzw() {
        return this.userRatingsTotal;
    }

    @Nullable
    final Integer zzx() {
        return this.utcOffset;
    }

    @Nullable
    final String zzy() {
        return this.businessStatus;
    }

    @Nullable
    final String zzz() {
        return this.formattedAddress;
    }
}
