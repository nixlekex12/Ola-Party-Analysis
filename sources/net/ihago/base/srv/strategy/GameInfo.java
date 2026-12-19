package net.ihago.base.srv.strategy;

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
    public static final String DEFAULT_GICON = "";
    public static final String DEFAULT_GID = "";
    public static final String DEFAULT_IM = "";
    public static final String DEFAULT_MEDAL_ICON = "";
    public static final String DEFAULT_MEDAL_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String gicon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String im;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String medal_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String medal_id;

    @WireField(adapter = "net.ihago.base.srv.strategy.GameInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 5)
    public final List<GameInfo> popular;

    public static final class Builder extends Message.Builder<GameInfo, Builder> {
        public String desc;
        public String gicon;
        public String gid;
        public String im;
        public String medal_icon;
        public String medal_id;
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
            return new GameInfo(this.gid, this.medal_icon, this.medal_id, this.desc, this.popular, this.im, this.gicon, super.buildUnknownFields());
        }

        public Builder desc(String r1) {
            this.desc = r1;
            return this;
        }

        public Builder gicon(String r1) {
            this.gicon = r1;
            return this;
        }

        public Builder gid(String r1) {
            this.gid = r1;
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

    public GameInfo(String r10, String r11, String r12, String r13, List<GameInfo> r14, String r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GameInfo(String r2, String r3, String r4, String r5, List<GameInfo> r6, String r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.gid = r2;
        this.medal_icon = r3;
        this.medal_id = r4;
        this.desc = r5;
        this.popular = Internal.immutableCopyOf("popular", r6);
        this.im = r7;
        this.gicon = r8;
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
    L25:
        return false;
    L11:
        if (Internal.equals(this.gid, r6.gid) == false) goto L25;
        if (Internal.equals(this.medal_icon, r6.medal_icon) == false) goto L25;
        if (Internal.equals(this.medal_id, r6.medal_id) == false) goto L25;
        if (Internal.equals(this.desc, r6.desc) == false) goto L25;
        if (this.popular.equals(r6.popular) == false) goto L25;
        if (Internal.equals(this.im, r6.im) == false) goto L25;
        if (Internal.equals(this.gicon, r6.gicon) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.gid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.medal_icon;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.medal_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.desc;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this.popular.hashCode()) * 37;
        String r15 = this.im;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.gicon;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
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
    L29:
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
        r0.medal_icon = this.medal_icon;
        r0.medal_id = this.medal_id;
        r0.desc = this.desc;
        r0.popular = Internal.copyOf(this.popular);
        r0.im = this.im;
        r0.gicon = this.gicon;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
