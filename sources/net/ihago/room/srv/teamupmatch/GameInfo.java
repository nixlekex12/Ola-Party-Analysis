package net.ihago.room.srv.teamupmatch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameInfo extends AndroidMessage<GameInfo, Builder> {
    public static final ProtoAdapter<GameInfo> ADAPTER = null;
    public static final Parcelable.Creator<GameInfo> CREATOR = null;
    public static final String DEFAULT_DECLARATION = "";
    public static final String DEFAULT_GID = "";
    public static final String DEFAULT_MILITARY_IMG = "";
    public static final String DEFAULT_MILITARY_INFO_STR = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String declaration;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String gid;

    @WireField(adapter = "net.ihago.room.srv.teamupmatch.GameFieldValue#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<GameFieldValue> info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String military_img;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String military_info_str;

    public static final class Builder extends Message.Builder<GameInfo, Builder> {
        public String declaration;
        public String gid;
        public List<GameFieldValue> info;
        public String military_img;
        public String military_info_str;

        public Builder() {
            this.info = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameInfo build() {
            return new GameInfo(this.gid, this.info, this.military_info_str, this.military_img, this.declaration, super.buildUnknownFields());
        }

        public Builder declaration(String r1) {
            this.declaration = r1;
            return this;
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder info(List<GameFieldValue> r1) {
            Internal.checkElementsNotNull(r1);
            this.info = r1;
            return this;
        }

        public Builder military_img(String r1) {
            this.military_img = r1;
            return this;
        }

        public Builder military_info_str(String r1) {
            this.military_info_str = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GameInfo> r0 = ProtoAdapter.newMessageAdapter(GameInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GameInfo(String r8, List<GameFieldValue> r9, String r10, String r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GameInfo(String r2, List<GameFieldValue> r3, String r4, String r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.gid = r2;
        this.info = Internal.immutableCopyOf("info", r3);
        this.military_info_str = r4;
        this.military_img = r5;
        this.declaration = r6;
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
    L21:
        return false;
    L11:
        if (Internal.equals(this.gid, r6.gid) == false) goto L21;
        if (this.info.equals(r6.info) == false) goto L21;
        if (Internal.equals(this.military_info_str, r6.military_info_str) == false) goto L21;
        if (Internal.equals(this.military_img, r6.military_img) == false) goto L21;
        if (Internal.equals(this.declaration, r6.declaration) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.gid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.info.hashCode()) * 37;
        String r6 = this.military_info_str;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.military_img;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.declaration;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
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
        r0.gid = this.gid;
        r0.info = Internal.copyOf(this.info);
        r0.military_info_str = this.military_info_str;
        r0.military_img = this.military_img;
        r0.declaration = this.declaration;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
