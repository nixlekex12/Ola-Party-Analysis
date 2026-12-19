package com.facebook;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.facebook.internal.a1;
import com.facebook.internal.z0;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class Profile implements Parcelable {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<Profile> CREATOR = null;

    @NotNull
    public static final b Companion = null;
    private static final String TAG = null;

    @Nullable
    private final String firstName;

    @Nullable
    private final String id;

    @Nullable
    private final String lastName;

    @Nullable
    private final Uri linkUri;

    @Nullable
    private final String middleName;

    @Nullable
    private final String name;

    @Nullable
    private final Uri pictureUri;

    @Metadata
    public static final class a implements Parcelable.Creator<Profile> {
        a() {
        }

        @NotNull
        public Profile a(@NotNull Parcel r3) {
            Intrinsics.checkNotNullParameter(r3, "source");
            return new Profile(r3, null);
        }

        @NotNull
        public Profile[] b(int r1) {
            return new Profile[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ Profile createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ Profile[] newArray(int r1) {
            return b(r1);
        }
    }

    @Metadata
    public static final class b {

        @Metadata
        public static final class a implements z0.a {
            a() {
            }

            @Override // com.facebook.internal.z0.a
            public void a(@Nullable JSONObject r12) {
                Uri r0 = null;
                if (r12 != null) goto L5;
                String r3 = null;
            L6:
                if (r3 != null) goto L9;
                Log.w(Profile.access$getTAG$cp(), "No user ID returned on Me request");
                return;
            L9:
                String r1 = r12.optString("link");
                String r2 = r12.optString("profile_picture", null);
                String r4 = r12.optString("first_name");
                String r5 = r12.optString("middle_name");
                String r6 = r12.optString("last_name");
                String r7 = r12.optString("name");
                if (r1 == null) goto L12;
                Uri r8 = Uri.parse(r1);
            L13:
                if (r2 == null) goto L15;
                r0 = Uri.parse(r2);
            L15:
                Profile.Companion.c(new Profile(r3, r4, r5, r6, r7, r8, r0));
                return;
            L12:
                r8 = null;
                goto L13
            L5:
                r3 = r12.optString("id");
                goto L6
            }

            @Override // com.facebook.internal.z0.a
            public void b(@Nullable FacebookException r3) {
                Log.e(Profile.access$getTAG$cp(), Intrinsics.o("Got unexpected exception: ", r3));
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        public final void a() {
            AccessToken.d r0 = AccessToken.Companion;
            AccessToken r1 = r0.i();
            if (r1 != null) goto L6;
            return;
        L6:
            if (r0.k() == true) goto L9;
            c(null);
            return;
        L9:
            z0 r2 = z0.a;
            z0.H(r1.getToken(), new a());
        }

        @JvmStatic
        @Nullable
        public final Profile b() {
            return e0.d.a().c();
        }

        @JvmStatic
        public final void c(@Nullable Profile r2) {
            e0.d.a().f(r2);
        }
    }

    static {
        Companion = new b(null);
        TAG = Profile.class.getSimpleName();
        CREATOR = new a();
    }

    private Profile(Parcel r3) {
        this.id = r3.readString();
        this.firstName = r3.readString();
        this.middleName = r3.readString();
        this.lastName = r3.readString();
        this.name = r3.readString();
        String r0 = r3.readString();
        Uri r1 = null;
        if (r0 != null) goto L5;
        Uri r2 = null;
    L6:
        this.linkUri = r2;
        String r4 = r3.readString();
        if (r4 == null) goto L10;
        r1 = Uri.parse(r4);
    L10:
        this.pictureUri = r1;
        return;
    L5:
        r2 = Uri.parse(r0);
        goto L6
    }

    public /* synthetic */ Profile(Parcel r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    @JvmOverloads
    public Profile(@Nullable String r11, @Nullable String r12, @Nullable String r13, @Nullable String r14, @Nullable String r15, @Nullable Uri r16) {
        this(r11, r12, r13, r14, r15, r16, null, 64, null);
    }

    @JvmOverloads
    public Profile(@Nullable String r2, @Nullable String r3, @Nullable String r4, @Nullable String r5, @Nullable String r6, @Nullable Uri r7, @Nullable Uri r8) {
        a1.n(r2, "id");
        this.id = r2;
        this.firstName = r3;
        this.middleName = r4;
        this.lastName = r5;
        this.name = r6;
        this.linkUri = r7;
        this.pictureUri = r8;
    }

    public /* synthetic */ Profile(String r10, String r11, String r12, String r13, String r14, Uri r15, Uri r16, int r17, DefaultConstructorMarker r18) {
        if ((r17 & 64) == 0) goto L5;
        Uri r8 = null;
    L6:
        this(r10, r11, r12, r13, r14, r15, r8);
        return;
    L5:
        r8 = r16;
        goto L6
    }

    public Profile(@NotNull JSONObject r3) {
        Intrinsics.checkNotNullParameter(r3, "jsonObject");
        Uri r1 = null;
        this.id = r3.optString("id", null);
        this.firstName = r3.optString("first_name", null);
        this.middleName = r3.optString("middle_name", null);
        this.lastName = r3.optString("last_name", null);
        this.name = r3.optString("name", null);
        String r0 = r3.optString("link_uri", null);
        if (r0 != null) goto L5;
        Uri r2 = null;
    L6:
        this.linkUri = r2;
        String r4 = r3.optString("picture_uri", null);
        if (r4 == null) goto L10;
        r1 = Uri.parse(r4);
    L10:
        this.pictureUri = r1;
        return;
    L5:
        r2 = Uri.parse(r0);
        goto L6
    }

    public static final /* synthetic */ String access$getTAG$cp() {
        return TAG;
    }

    @JvmStatic
    public static final void fetchProfileForCurrentAccessToken() {
        Companion.a();
    }

    @JvmStatic
    @Nullable
    public static final Profile getCurrentProfile() {
        return Companion.b();
    }

    @JvmStatic
    public static final void setCurrentProfile(@Nullable Profile r1) {
        Companion.c(r1);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Profile) == true) goto L8;
        return false;
    L8:
        String r1 = this.id;
        if (r1 != null) goto L13;
        if (((Profile) r5).id != null) goto L13;
    L14:
        String r2 = this.firstName;
        if (r2 != null) goto L19;
        if (((Profile) r5).firstName != null) goto L19;
    L20:
        String r3 = this.middleName;
        if (r3 != null) goto L25;
        if (((Profile) r5).middleName != null) goto L25;
    L26:
        String r4 = this.lastName;
        if (r4 != null) goto L31;
        if (((Profile) r5).lastName != null) goto L31;
    L32:
        String r6 = this.name;
        if (r6 != null) goto L37;
        if (((Profile) r5).name != null) goto L37;
    L38:
        Uri r7 = this.linkUri;
        if (r7 != null) goto L43;
        if (((Profile) r5).linkUri != null) goto L43;
    L44:
        Uri r8 = this.pictureUri;
        if (r8 != null) goto L49;
        if (((Profile) r5).pictureUri != null) goto L49;
        return true;
    L49:
        if (Intrinsics.c(r8, ((Profile) r5).pictureUri) == true) goto L54;
    L51:
        return false;
    L54:
        return true;
    L43:
        if (Intrinsics.c(r7, ((Profile) r5).linkUri) == false) goto L51;
    L37:
        if (Intrinsics.c(r6, ((Profile) r5).name) == false) goto L51;
    L31:
        if (Intrinsics.c(r4, ((Profile) r5).lastName) == false) goto L51;
    L25:
        if (Intrinsics.c(r3, ((Profile) r5).middleName) == false) goto L51;
    L19:
        if (Intrinsics.c(r2, ((Profile) r5).firstName) == false) goto L51;
    L13:
        if (Intrinsics.c(r1, ((Profile) r5).id) == false) goto L51;
        goto L14
    }

    @Nullable
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    public final Uri getLinkUri() {
        return this.linkUri;
    }

    @Nullable
    public final String getMiddleName() {
        return this.middleName;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final Uri getPictureUri() {
        return this.pictureUri;
    }

    @NotNull
    public final Uri getProfilePictureUri(int r4, int r5) {
        Uri r0 = this.pictureUri;
        if (r0 == null) goto L5;
        return r0;
    L5:
        AccessToken.d r1 = AccessToken.Companion;
        if (r1.k() == false) goto L11;
        AccessToken r2 = r1.i();
        if (r2 != null) goto L10;
        String r3 = null;
    L13:
        return com.facebook.internal.f0.f.a(this.id, r4, r5, r3);
    L10:
        r3 = r2.getToken();
        goto L13
    L11:
        r3 = "";
        goto L13
    }

    public int hashCode() {
        String r0 = this.id;
        if (r0 == null) goto L5;
        int r1 = r0.hashCode();
    L6:
        int r2 = 527 + r1;
        String r3 = this.firstName;
        if (r3 == null) goto L9;
        r2 = (r2 * 31) + r3.hashCode();
    L9:
        String r4 = this.middleName;
        if (r4 == null) goto L12;
        r2 = (r2 * 31) + r4.hashCode();
    L12:
        String r5 = this.lastName;
        if (r5 == null) goto L15;
        r2 = (r2 * 31) + r5.hashCode();
    L15:
        String r6 = this.name;
        if (r6 == null) goto L18;
        r2 = (r2 * 31) + r6.hashCode();
    L18:
        Uri r7 = this.linkUri;
        if (r7 == null) goto L21;
        r2 = (r2 * 31) + r7.hashCode();
    L21:
        Uri r8 = this.pictureUri;
        if (r8 != null) goto L24;
        return r2;
    L24:
        return (r2 * 31) + r8.hashCode();
    L5:
        r1 = 0;
        goto L6
    }

    @Nullable
    public final JSONObject toJSONObject() {
        JSONObject r0 = new JSONObject();
        r0.put("id", this.id);     // Catch: JSONException -> L10
        r0.put("first_name", this.firstName);     // Catch: JSONException -> L10
        r0.put("middle_name", this.middleName);     // Catch: JSONException -> L10
        r0.put("last_name", this.lastName);     // Catch: JSONException -> L10
        r0.put("name", this.name);     // Catch: JSONException -> L10
        Uri r1 = this.linkUri;     // Catch: JSONException -> L10
        if (r1 == null) goto L6;
        r0.put("link_uri", r1.toString());     // Catch: JSONException -> L10
    L6:
        Uri r2 = this.pictureUri;     // Catch: JSONException -> L10
        if (r2 == null) goto L9;
        r0.put("picture_uri", r2.toString());     // Catch: JSONException -> L10
    L9:
        return r0;
    L10:
        return null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "dest");
        r2.writeString(this.id);
        r2.writeString(this.firstName);
        r2.writeString(this.middleName);
        r2.writeString(this.lastName);
        r2.writeString(this.name);
        Uri r4 = this.linkUri;
        String r0 = null;
        if (r4 != null) goto L5;
        String r5 = null;
    L6:
        r2.writeString(r5);
        Uri r6 = this.pictureUri;
        if (r6 == null) goto L10;
        r0 = r6.toString();
    L10:
        r2.writeString(r0);
        return;
    L5:
        r5 = r4.toString();
        goto L6
    }
}
