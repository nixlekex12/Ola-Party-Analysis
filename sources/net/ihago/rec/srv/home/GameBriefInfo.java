package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameBriefInfo extends AndroidMessage<GameBriefInfo, Builder> {
    public static final ProtoAdapter<GameBriefInfo> ADAPTER = null;
    public static final Parcelable.Creator<GameBriefInfo> CREATOR = null;
    public static final String DEFAULT_BANNER_IMG_COLOR = "";
    public static final String DEFAULT_DESC = "";
    public static final Integer DEFAULT_GAME_MODE = null;
    public static final String DEFAULT_GID = "";
    public static final String DEFAULT_ICON = "";
    public static final String DEFAULT_IM_ICON = "";
    public static final String DEFAULT_NAME = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String banner_img_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer game_mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String im_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    public static final class Builder extends Message.Builder<GameBriefInfo, Builder> {
        public String banner_img_color;
        public String desc;
        public int game_mode;
        public String gid;
        public String icon;
        public String im_icon;
        public String name;

        public Builder() {
        }

        public Builder banner_img_color(String r1) {
            this.banner_img_color = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameBriefInfo build() {
            return new GameBriefInfo(this.gid, this.name, Integer.valueOf(this.game_mode), this.banner_img_color, this.desc, this.im_icon, this.icon, super.buildUnknownFields());
        }

        public Builder desc(String r1) {
            this.desc = r1;
            return this;
        }

        public Builder game_mode(Integer r1) {
            this.game_mode = r1.intValue();
            return this;
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder im_icon(String r1) {
            this.im_icon = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GameBriefInfo> r0 = ProtoAdapter.newMessageAdapter(GameBriefInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GAME_MODE = 0;
    }

    public GameBriefInfo(String r10, String r11, Integer r12, String r13, String r14, String r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GameBriefInfo(String r2, String r3, Integer r4, String r5, String r6, String r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.gid = r2;
        this.name = r3;
        this.game_mode = r4;
        this.banner_img_color = r5;
        this.desc = r6;
        this.im_icon = r7;
        this.icon = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameBriefInfo) == true) goto L8;
        return false;
    L8:
        GameBriefInfo r6 = (GameBriefInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.gid, r6.gid) == false) goto L25;
        if (Internal.equals(this.name, r6.name) == false) goto L25;
        if (Internal.equals(this.game_mode, r6.game_mode) == false) goto L25;
        if (Internal.equals(this.banner_img_color, r6.banner_img_color) == false) goto L25;
        if (Internal.equals(this.desc, r6.desc) == false) goto L25;
        if (Internal.equals(this.im_icon, r6.im_icon) == false) goto L25;
        if (Internal.equals(this.icon, r6.icon) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.gid;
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
        Integer r9 = this.game_mode;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.banner_img_color;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.desc;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.im_icon;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.icon;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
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
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.gid = this.gid;
        r0.name = this.name;
        r0.game_mode = this.game_mode.intValue();
        r0.banner_img_color = this.banner_img_color;
        r0.desc = this.desc;
        r0.im_icon = this.im_icon;
        r0.icon = this.icon;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
