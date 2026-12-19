package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetClearUserScoreRecordReq extends AndroidMessage<GetClearUserScoreRecordReq, Builder> {
    public static final ProtoAdapter<GetClearUserScoreRecordReq> ADAPTER = null;
    public static final Parcelable.Creator<GetClearUserScoreRecordReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> date;

    public static final class Builder extends Message.Builder<GetClearUserScoreRecordReq, Builder> {
        public List<String> date;

        public Builder() {
            this.date = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetClearUserScoreRecordReq build() {
            return new GetClearUserScoreRecordReq(this.date, super.buildUnknownFields());
        }

        public Builder date(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.date = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetClearUserScoreRecordReq> r0 = ProtoAdapter.newMessageAdapter(GetClearUserScoreRecordReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetClearUserScoreRecordReq(List<String> r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetClearUserScoreRecordReq(List<String> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.date = Internal.immutableCopyOf("date", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetClearUserScoreRecordReq) == true) goto L8;
        return false;
    L8:
        GetClearUserScoreRecordReq r6 = (GetClearUserScoreRecordReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.date.equals(r6.date) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.date.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.date = Internal.copyOf(this.date);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
