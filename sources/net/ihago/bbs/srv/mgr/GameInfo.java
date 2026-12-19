package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GameInfo extends AndroidMessage<GameInfo, Builder> {
    public static final ProtoAdapter<GameInfo> ADAPTER = null;
    public static final Parcelable.Creator<GameInfo> CREATOR = null;
    public static final String DEFAULT_DESC = "";
    public static final String DEFAULT_GID = "";
    public static final String DEFAULT_ICON = "";
    public static final String DEFAULT_IM = "";
    public static final String DEFAULT_MEDAL_ICON = "";
    public static final String DEFAULT_MEDAL_ID = "";
    public static final String DEFAULT_NAME = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String im;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String medal_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String medal_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.GameInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 20)
    public final List<GameInfo> popular;

    public static final class Builder extends Message.Builder<GameInfo, Builder> {
        public String desc;
        public String gid;
        public String icon;
        public String im;
        public String medal_icon;
        public String medal_id;
        public String name;
        public List<GameInfo> popular;

        public Builder() {
            this.popular = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameInfo build() {
            return new GameInfo(this.gid, this.name, this.icon, this.medal_icon, this.medal_id, this.desc, this.im, this.popular, super.buildUnknownFields());
        }

        public Builder desc(String r1) {
            this.desc = r1;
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

        public Builder im(String r1) {
            this.im = r1;
            return this;
        }

        public Builder medal_icon(String r1) {
            this.medal_icon = r1;
            return this;
        }

        public Builder medal_id(String r1) {
            this.medal_id = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder popular(List<GameInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.popular = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GameInfo> r0 = ProtoAdapter.newMessageAdapter(GameInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GameInfo(String r11, String r12, String r13, String r14, String r15, String r16, String r17, List<GameInfo> r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public GameInfo(String r2, String r3, String r4, String r5, String r6, String r7, String r8, List<GameInfo> r9, ByteString r10) {
        super(ADAPTER, r10);
        this.gid = r2;
        this.name = r3;
        this.icon = r4;
        this.medal_icon = r5;
        this.medal_id = r6;
        this.desc = r7;
        this.im = r8;
        this.popular = Internal.immutableCopyOf("popular", r9);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameInfo) == true) goto L8;
        return false;
    L8:
        GameInfo r6 = (GameInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.gid, r6.gid) == false) goto L27;
        if (Internal.equals(this.name, r6.name) == false) goto L27;
        if (Internal.equals(this.icon, r6.icon) == false) goto L27;
        if (Internal.equals(this.medal_icon, r6.medal_icon) == false) goto L27;
        if (Internal.equals(this.medal_id, r6.medal_id) == false) goto L27;
        if (Internal.equals(this.desc, r6.desc) == false) goto L27;
        if (Internal.equals(this.im, r6.im) == false) goto L27;
        if (this.popular.equals(r6.popular) == false) goto L27;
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
        String r9 = this.icon;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.medal_icon;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.medal_id;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.desc;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.im;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = ((r20 + r3) * 37) + this.popular.hashCode();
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
        r0.icon = this.icon;
        r0.medal_icon = this.medal_icon;
        r0.medal_id = this.medal_id;
        r0.desc = this.desc;
        r0.im = this.im;
        r0.popular = Internal.copyOf(this.popular);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
