package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetBBSInfringementRecordRes extends AndroidMessage<GetBBSInfringementRecordRes, Builder> {
    public static final ProtoAdapter<GetBBSInfringementRecordRes> ADAPTER = null;
    public static final Parcelable.Creator<GetBBSInfringementRecordRes> CREATOR = null;
    public static final String DEFAULT_EXPORT_FILE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String export_file;

    @WireField(adapter = "net.ihago.inform.srv.mgr.InfringementRecord#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<InfringementRecord> list;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetBBSInfringementRecordRes, Builder> {
        public String export_file;
        public List<InfringementRecord> list;
        public Result result;

        public Builder() {
            this.list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetBBSInfringementRecordRes build() {
            return new GetBBSInfringementRecordRes(this.result, this.list, this.export_file, super.buildUnknownFields());
        }

        public Builder export_file(String r1) {
            this.export_file = r1;
            return this;
        }

        public Builder list(List<InfringementRecord> r1) {
            Internal.checkElementsNotNull(r1);
            this.list = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetBBSInfringementRecordRes> r0 = ProtoAdapter.newMessageAdapter(GetBBSInfringementRecordRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetBBSInfringementRecordRes(Result r2, List<InfringementRecord> r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetBBSInfringementRecordRes(Result r2, List<InfringementRecord> r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.list = Internal.immutableCopyOf("list", r3);
        this.export_file = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetBBSInfringementRecordRes) == true) goto L8;
        return false;
    L8:
        GetBBSInfringementRecordRes r6 = (GetBBSInfringementRecordRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.list.equals(r6.list) == false) goto L17;
        if (Internal.equals(this.export_file, r6.export_file) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.list.hashCode()) * 37;
        String r6 = this.export_file;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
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
        r0.result = this.result;
        r0.list = Internal.copyOf(this.list);
        r0.export_file = this.export_file;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
