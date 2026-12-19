package net.ihago.base.srv.splash;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class UserPreloadSplashInfo extends AndroidMessage<UserPreloadSplashInfo, Builder> {
    public static final ProtoAdapter<UserPreloadSplashInfo> ADAPTER = null;
    public static final Parcelable.Creator<UserPreloadSplashInfo> CREATOR = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final Integer DEFAULT_RESOURCE_TYPE = null;
    public static final String DEFAULT_RESOURCE_URL = "";
    public static final String DEFAULT_SPLASH_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 5)
    public final List<String> rank_user_images;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer resource_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String resource_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String splash_id;

    public static final class Builder extends Message.Builder<UserPreloadSplashInfo, Builder> {
        public String game_id;
        public List<String> rank_user_images;
        public int resource_type;
        public String resource_url;
        public String splash_id;

        public Builder() {
            this.rank_user_images = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UserPreloadSplashInfo build() {
            return new UserPreloadSplashInfo(this.splash_id, this.resource_url, Integer.valueOf(this.resource_type), this.game_id, this.rank_user_images, super.buildUnknownFields());
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder rank_user_images(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.rank_user_images = r1;
            return this;
        }

        public Builder resource_type(Integer r1) {
            this.resource_type = r1.intValue();
            return this;
        }

        public Builder resource_url(String r1) {
            this.resource_url = r1;
            return this;
        }

        public Builder splash_id(String r1) {
            this.splash_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UserPreloadSplashInfo> r0 = ProtoAdapter.newMessageAdapter(UserPreloadSplashInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RESOURCE_TYPE = 0;
    }

    public UserPreloadSplashInfo(String r8, String r9, Integer r10, String r11, List<String> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public UserPreloadSplashInfo(String r2, String r3, Integer r4, String r5, List<String> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.splash_id = r2;
        this.resource_url = r3;
        this.resource_type = r4;
        this.game_id = r5;
        this.rank_user_images = Internal.immutableCopyOf("rank_user_images", r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserPreloadSplashInfo) == true) goto L8;
        return false;
    L8:
        UserPreloadSplashInfo r6 = (UserPreloadSplashInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.splash_id, r6.splash_id) == false) goto L21;
        if (Internal.equals(this.resource_url, r6.resource_url) == false) goto L21;
        if (Internal.equals(this.resource_type, r6.resource_type) == false) goto L21;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L21;
        if (this.rank_user_images.equals(r6.rank_user_images) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.splash_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.resource_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.resource_type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.game_id;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((r11 + r3) * 37) + this.rank_user_images.hashCode();
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.splash_id = this.splash_id;
        r0.resource_url = this.resource_url;
        r0.resource_type = this.resource_type.intValue();
        r0.game_id = this.game_id;
        r0.rank_user_images = Internal.copyOf(this.rank_user_images);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
