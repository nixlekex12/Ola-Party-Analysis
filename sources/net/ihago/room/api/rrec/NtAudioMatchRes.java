package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NtAudioMatchRes extends AndroidMessage<NtAudioMatchRes, Builder> {
    public static final ProtoAdapter<NtAudioMatchRes> ADAPTER = null;
    public static final Parcelable.Creator<NtAudioMatchRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.api.rrec.NtAudioMatchCard#ADAPTER", tag = 2)
    public final NtAudioMatchCard matched_card;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<NtAudioMatchRes, Builder> {
        public NtAudioMatchCard matched_card;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NtAudioMatchRes build() {
            return new NtAudioMatchRes(this.result, this.matched_card, super.buildUnknownFields());
        }

        public Builder matched_card(NtAudioMatchCard r1) {
            this.matched_card = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<NtAudioMatchRes> r0 = ProtoAdapter.newMessageAdapter(NtAudioMatchRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public NtAudioMatchRes(Result r2, NtAudioMatchCard r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public NtAudioMatchRes(Result r2, NtAudioMatchCard r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.matched_card = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NtAudioMatchRes) == true) goto L8;
        return false;
    L8:
        NtAudioMatchRes r6 = (NtAudioMatchRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (Internal.equals(this.matched_card, r6.matched_card) == false) goto L15;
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
        int r5 = (r1 + r4) * 37;
        NtAudioMatchCard r6 = this.matched_card;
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
        r0.matched_card = this.matched_card;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
