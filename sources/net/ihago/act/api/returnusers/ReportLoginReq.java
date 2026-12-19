package net.ihago.act.api.returnusers;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ReportLoginReq extends AndroidMessage<ReportLoginReq, Builder> {
    public static final ProtoAdapter<ReportLoginReq> ADAPTER = null;
    public static final Parcelable.Creator<ReportLoginReq> CREATOR = null;
    public static final Boolean DEFAULT_IS_RED = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> games;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean is_red;

    public static final class Builder extends Message.Builder<ReportLoginReq, Builder> {
        public List<String> games;
        public boolean is_red;

        public Builder() {
            this.games = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ReportLoginReq build() {
            return new ReportLoginReq(Boolean.valueOf(this.is_red), this.games, super.buildUnknownFields());
        }

        public Builder games(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.games = r1;
            return this;
        }

        public Builder is_red(Boolean r1) {
            this.is_red = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ReportLoginReq> r0 = ProtoAdapter.newMessageAdapter(ReportLoginReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_RED = Boolean.FALSE;
    }

    public ReportLoginReq(Boolean r2, List<String> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ReportLoginReq(Boolean r2, List<String> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.is_red = r2;
        this.games = Internal.immutableCopyOf("games", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ReportLoginReq) == true) goto L8;
        return false;
    L8:
        ReportLoginReq r6 = (ReportLoginReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.is_red, r6.is_red) == false) goto L15;
        if (this.games.equals(r6.games) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.is_red;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.games.hashCode();
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.is_red = this.is_red.booleanValue();
        r0.games = Internal.copyOf(this.games);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
