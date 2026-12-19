package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GameMeta extends AndroidMessage<GameMeta, Builder> {
    public static final ProtoAdapter<GameMeta> ADAPTER = null;
    public static final Parcelable.Creator<GameMeta> CREATOR = null;
    public static final String DEFAULT_COVER = "";
    public static final String DEFAULT_JUMP_LINK_STAR = "";
    public static final String DEFAULT_JUMP_LINK_TOTAL = "";
    public static final String DEFAULT_JUMP_LINK_USER = "";
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_POST_BANNER_ICON = "";
    public static final String DEFAULT_VIDEO_PAGE_ICON = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String cover;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String jump_link_star;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String jump_link_total;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String jump_link_user;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String post_banner_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String video_page_icon;

    public static final class Builder extends Message.Builder<GameMeta, Builder> {
        public String cover;
        public String jump_link_star;
        public String jump_link_total;
        public String jump_link_user;
        public String name;
        public String post_banner_icon;
        public String video_page_icon;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameMeta build() {
            return new GameMeta(this.jump_link_star, this.jump_link_user, this.jump_link_total, this.post_banner_icon, this.video_page_icon, this.cover, this.name, super.buildUnknownFields());
        }

        public Builder cover(String r1) {
            this.cover = r1;
            return this;
        }

        public Builder jump_link_star(String r1) {
            this.jump_link_star = r1;
            return this;
        }

        public Builder jump_link_total(String r1) {
            this.jump_link_total = r1;
            return this;
        }

        public Builder jump_link_user(String r1) {
            this.jump_link_user = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder post_banner_icon(String r1) {
            this.post_banner_icon = r1;
            return this;
        }

        public Builder video_page_icon(String r1) {
            this.video_page_icon = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GameMeta> r0 = ProtoAdapter.newMessageAdapter(GameMeta.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GameMeta(String r10, String r11, String r12, String r13, String r14, String r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GameMeta(String r2, String r3, String r4, String r5, String r6, String r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.jump_link_star = r2;
        this.jump_link_user = r3;
        this.jump_link_total = r4;
        this.post_banner_icon = r5;
        this.video_page_icon = r6;
        this.cover = r7;
        this.name = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameMeta) == true) goto L8;
        return false;
    L8:
        GameMeta r6 = (GameMeta) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.jump_link_star, r6.jump_link_star) == false) goto L25;
        if (Internal.equals(this.jump_link_user, r6.jump_link_user) == false) goto L25;
        if (Internal.equals(this.jump_link_total, r6.jump_link_total) == false) goto L25;
        if (Internal.equals(this.post_banner_icon, r6.post_banner_icon) == false) goto L25;
        if (Internal.equals(this.video_page_icon, r6.video_page_icon) == false) goto L25;
        if (Internal.equals(this.cover, r6.cover) == false) goto L25;
        if (Internal.equals(this.name, r6.name) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.jump_link_star;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.jump_link_user;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.jump_link_total;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.post_banner_icon;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.video_page_icon;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.cover;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.name;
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
        r0.jump_link_star = this.jump_link_star;
        r0.jump_link_user = this.jump_link_user;
        r0.jump_link_total = this.jump_link_total;
        r0.post_banner_icon = this.post_banner_icon;
        r0.video_page_icon = this.video_page_icon;
        r0.cover = this.cover;
        r0.name = this.name;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
