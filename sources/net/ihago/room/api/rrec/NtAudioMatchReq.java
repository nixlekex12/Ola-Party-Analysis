package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NtAudioMatchReq extends AndroidMessage<NtAudioMatchReq, Builder> {
    public static final ProtoAdapter<NtAudioMatchReq> ADAPTER = null;
    public static final Parcelable.Creator<NtAudioMatchReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.api.rrec.NtAudioMatchCard#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<NtAudioMatchCard> matched_card_history;

    public static final class Builder extends Message.Builder<NtAudioMatchReq, Builder> {
        public List<NtAudioMatchCard> matched_card_history;

        public Builder() {
            this.matched_card_history = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NtAudioMatchReq build() {
            return new NtAudioMatchReq(this.matched_card_history, super.buildUnknownFields());
        }

        public Builder matched_card_history(List<NtAudioMatchCard> r1) {
            Internal.checkElementsNotNull(r1);
            this.matched_card_history = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<NtAudioMatchReq> r0 = ProtoAdapter.newMessageAdapter(NtAudioMatchReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public NtAudioMatchReq(List<NtAudioMatchCard> r2) {
        this(r2, ByteString.EMPTY);
    }

    public NtAudioMatchReq(List<NtAudioMatchCard> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.matched_card_history = Internal.immutableCopyOf("matched_card_history", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NtAudioMatchReq) == true) goto L8;
        return false;
    L8:
        NtAudioMatchReq r6 = (NtAudioMatchReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.matched_card_history.equals(r6.matched_card_history) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.matched_card_history.hashCode();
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
        r0.matched_card_history = Internal.copyOf(this.matched_card_history);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
