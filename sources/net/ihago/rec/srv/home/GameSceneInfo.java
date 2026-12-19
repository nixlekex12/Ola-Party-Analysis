package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameSceneInfo extends AndroidMessage<GameSceneInfo, Builder> {
    public static final ProtoAdapter<GameSceneInfo> ADAPTER = null;
    public static final Parcelable.Creator<GameSceneInfo> CREATOR = null;
    public static final String DEFAULT_BG_URL = "";
    public static final String DEFAULT_GAME_ID = "";
    public static final String DEFAULT_GAME_PKG_NAME = "";
    public static final String DEFAULT_NAME = "";
    public static final Integer DEFAULT_POS = null;
    public static final String DEFAULT_PREVIEW_URL = "";
    public static final String DEFAULT_SCENE_ID = "";
    public static final String DEFAULT_SMALL_COVER_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String bg_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String game_pkg_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer pos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String preview_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String scene_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String small_cover_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final Map<String, String> zip_urls;

    public static final class Builder extends Message.Builder<GameSceneInfo, Builder> {
        public String bg_url;
        public String game_id;
        public String game_pkg_name;
        public String name;
        public int pos;
        public String preview_url;
        public String scene_id;
        public String small_cover_url;
        public Map<String, String> zip_urls;

        public Builder() {
            this.zip_urls = Internal.newMutableMap();
        }

        public Builder bg_url(String r1) {
            this.bg_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameSceneInfo build() {
            return new GameSceneInfo(this.scene_id, this.name, this.game_id, Integer.valueOf(this.pos), this.bg_url, this.preview_url, this.small_cover_url, this.zip_urls, this.game_pkg_name, super.buildUnknownFields());
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder game_pkg_name(String r1) {
            this.game_pkg_name = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder pos(Integer r1) {
            this.pos = r1.intValue();
            return this;
        }

        public Builder preview_url(String r1) {
            this.preview_url = r1;
            return this;
        }

        public Builder scene_id(String r1) {
            this.scene_id = r1;
            return this;
        }

        public Builder small_cover_url(String r1) {
            this.small_cover_url = r1;
            return this;
        }

        public Builder zip_urls(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.zip_urls = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GameSceneInfo> r0 = ProtoAdapter.newMessageAdapter(GameSceneInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_POS = 0;
    }

    public GameSceneInfo(String r12, String r13, String r14, Integer r15, String r16, String r17, String r18, Map<String, String> r19, String r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public GameSceneInfo(String r2, String r3, String r4, Integer r5, String r6, String r7, String r8, Map<String, String> r9, String r10, ByteString r11) {
        super(ADAPTER, r11);
        this.scene_id = r2;
        this.name = r3;
        this.game_id = r4;
        this.pos = r5;
        this.bg_url = r6;
        this.preview_url = r7;
        this.small_cover_url = r8;
        this.zip_urls = Internal.immutableCopyOf("zip_urls", r9);
        this.game_pkg_name = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameSceneInfo) == true) goto L8;
        return false;
    L8:
        GameSceneInfo r6 = (GameSceneInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.scene_id, r6.scene_id) == false) goto L29;
        if (Internal.equals(this.name, r6.name) == false) goto L29;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L29;
        if (Internal.equals(this.pos, r6.pos) == false) goto L29;
        if (Internal.equals(this.bg_url, r6.bg_url) == false) goto L29;
        if (Internal.equals(this.preview_url, r6.preview_url) == false) goto L29;
        if (Internal.equals(this.small_cover_url, r6.small_cover_url) == false) goto L29;
        if (this.zip_urls.equals(r6.zip_urls) == false) goto L29;
        if (Internal.equals(this.game_pkg_name, r6.game_pkg_name) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.scene_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.game_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.pos;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.bg_url;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.preview_url;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.small_cover_url;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (((r20 + r22) * 37) + this.zip_urls.hashCode()) * 37;
        String r24 = this.game_pkg_name;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L37:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.scene_id = this.scene_id;
        r0.name = this.name;
        r0.game_id = this.game_id;
        r0.pos = this.pos.intValue();
        r0.bg_url = this.bg_url;
        r0.preview_url = this.preview_url;
        r0.small_cover_url = this.small_cover_url;
        r0.zip_urls = Internal.copyOf(this.zip_urls);
        r0.game_pkg_name = this.game_pkg_name;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
