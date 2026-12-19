package net.ihago.channel.srv.innerpk;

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
public final class ContriShortNotify extends AndroidMessage<ContriShortNotify, Builder> {
    public static final ProtoAdapter<ContriShortNotify> ADAPTER = null;
    public static final Parcelable.Creator<ContriShortNotify> CREATOR = null;
    public static final String DEFAULT_PK_ID = "";
    public static final Integer DEFAULT_TEAM_FLAG = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.innerpk.RankItem#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<RankItem> contri_ranks;

    @WireField(adapter = "biz.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<UserInfo> joins;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String pk_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer team_flag;

    public static final class Builder extends Message.Builder<ContriShortNotify, Builder> {
        public List<RankItem> contri_ranks;
        public List<UserInfo> joins;
        public String pk_id;
        public int team_flag;

        public Builder() {
            this.contri_ranks = Internal.newMutableList();
            this.joins = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ContriShortNotify build() {
            return new ContriShortNotify(this.pk_id, Integer.valueOf(this.team_flag), this.contri_ranks, this.joins, super.buildUnknownFields());
        }

        public Builder contri_ranks(List<RankItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.contri_ranks = r1;
            return this;
        }

        public Builder joins(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.joins = r1;
            return this;
        }

        public Builder pk_id(String r1) {
            this.pk_id = r1;
            return this;
        }

        public Builder team_flag(Integer r1) {
            this.team_flag = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ContriShortNotify> r0 = ProtoAdapter.newMessageAdapter(ContriShortNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TEAM_FLAG = 0;
    }

    public ContriShortNotify(String r7, Integer r8, List<RankItem> r9, List<UserInfo> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public ContriShortNotify(String r2, Integer r3, List<RankItem> r4, List<UserInfo> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.pk_id = r2;
        this.team_flag = r3;
        this.contri_ranks = Internal.immutableCopyOf("contri_ranks", r4);
        this.joins = Internal.immutableCopyOf("joins", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ContriShortNotify) == true) goto L8;
        return false;
    L8:
        ContriShortNotify r6 = (ContriShortNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.pk_id, r6.pk_id) == false) goto L19;
        if (Internal.equals(this.team_flag, r6.team_flag) == false) goto L19;
        if (this.contri_ranks.equals(r6.contri_ranks) == false) goto L19;
        if (this.joins.equals(r6.joins) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.pk_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.team_flag;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((((r5 + r3) * 37) + this.contri_ranks.hashCode()) * 37) + this.joins.hashCode();
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.pk_id = this.pk_id;
        r0.team_flag = this.team_flag.intValue();
        r0.contri_ranks = Internal.copyOf(this.contri_ranks);
        r0.joins = Internal.copyOf(this.joins);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
