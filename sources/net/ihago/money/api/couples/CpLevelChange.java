package net.ihago.money.api.couples;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CpLevelChange extends AndroidMessage<CpLevelChange, Builder> {
    public static final ProtoAdapter<CpLevelChange> ADAPTER = null;
    public static final Parcelable.Creator<CpLevelChange> CREATOR = null;
    public static final Long DEFAULT_CP_LEVEL = null;
    public static final String DEFAULT_JUMP_URL = "";
    public static final String DEFAULT_MSG = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<UserInfo> cp_infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long cp_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String msg;

    public static final class Builder extends Message.Builder<CpLevelChange, Builder> {
        public List<UserInfo> cp_infos;
        public long cp_level;
        public String jump_url;
        public String msg;

        public Builder() {
            this.cp_infos = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CpLevelChange build() {
            return new CpLevelChange(this.cp_infos, Long.valueOf(this.cp_level), this.jump_url, this.msg, super.buildUnknownFields());
        }

        public Builder cp_infos(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.cp_infos = r1;
            return this;
        }

        public Builder cp_level(Long r3) {
            this.cp_level = r3.longValue();
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder msg(String r1) {
            this.msg = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CpLevelChange> r0 = ProtoAdapter.newMessageAdapter(CpLevelChange.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CP_LEVEL = 0L;
    }

    public CpLevelChange(List<UserInfo> r7, Long r8, String r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public CpLevelChange(List<UserInfo> r2, Long r3, String r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.cp_infos = Internal.immutableCopyOf("cp_infos", r2);
        this.cp_level = r3;
        this.jump_url = r4;
        this.msg = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CpLevelChange) == true) goto L8;
        return false;
    L8:
        CpLevelChange r6 = (CpLevelChange) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (this.cp_infos.equals(r6.cp_infos) == false) goto L19;
        if (Internal.equals(this.cp_level, r6.cp_level) == false) goto L19;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L19;
        if (Internal.equals(this.msg, r6.msg) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = ((unknownFields().hashCode() * 37) + this.cp_infos.hashCode()) * 37;
        Long r2 = this.cp_level;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.jump_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.msg;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.cp_infos = Internal.copyOf(this.cp_infos);
        r0.cp_level = this.cp_level.longValue();
        r0.jump_url = this.jump_url;
        r0.msg = this.msg;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
