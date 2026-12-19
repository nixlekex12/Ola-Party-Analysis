package net.ihago.show.api.pk;

import android.os.Parcelable;
import biz.ActivityEntry;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetPkInfoRes extends AndroidMessage<GetPkInfoRes, Builder> {
    public static final ProtoAdapter<GetPkInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetPkInfoRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.ActivityEntry#ADAPTER", tag = 13)
    public final ActivityEntry activity_entry;

    @WireField(adapter = "net.ihago.show.api.pk.ConnectInfo#ADAPTER", tag = 11)
    public final ConnectInfo connect_info;

    @WireField(adapter = "net.ihago.show.api.pk.PkPhaseInfo#ADAPTER", tag = 12)
    public final PkPhaseInfo pk_phase_info;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetPkInfoRes, Builder> {
        public ActivityEntry activity_entry;
        public ConnectInfo connect_info;
        public PkPhaseInfo pk_phase_info;
        public Result result;

        public Builder() {
        }

        public Builder activity_entry(ActivityEntry r1) {
            this.activity_entry = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPkInfoRes build() {
            return new GetPkInfoRes(this.result, this.connect_info, this.pk_phase_info, this.activity_entry, super.buildUnknownFields());
        }

        public Builder connect_info(ConnectInfo r1) {
            this.connect_info = r1;
            return this;
        }

        public Builder pk_phase_info(PkPhaseInfo r1) {
            this.pk_phase_info = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetPkInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetPkInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetPkInfoRes(Result r7, ConnectInfo r8, PkPhaseInfo r9, ActivityEntry r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetPkInfoRes(Result r2, ConnectInfo r3, PkPhaseInfo r4, ActivityEntry r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.connect_info = r3;
        this.pk_phase_info = r4;
        this.activity_entry = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPkInfoRes) == true) goto L8;
        return false;
    L8:
        GetPkInfoRes r6 = (GetPkInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.connect_info, r6.connect_info) == false) goto L19;
        if (Internal.equals(this.pk_phase_info, r6.pk_phase_info) == false) goto L19;
        if (Internal.equals(this.activity_entry, r6.activity_entry) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        ConnectInfo r6 = this.connect_info;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        PkPhaseInfo r9 = this.pk_phase_info;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        ActivityEntry r12 = this.activity_entry;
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
        r0.result = this.result;
        r0.connect_info = this.connect_info;
        r0.pk_phase_info = this.pk_phase_info;
        r0.activity_entry = this.activity_entry;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
