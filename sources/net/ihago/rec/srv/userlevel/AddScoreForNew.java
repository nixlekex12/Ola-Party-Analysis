package net.ihago.rec.srv.userlevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AddScoreForNew extends AndroidMessage<AddScoreForNew, Builder> {
    public static final ProtoAdapter<AddScoreForNew> ADAPTER = null;
    public static final Parcelable.Creator<AddScoreForNew> CREATOR = null;
    public static final Integer DEFAULT_ADD_SCORE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer add_score;

    public static final class Builder extends Message.Builder<AddScoreForNew, Builder> {
        public int add_score;

        public Builder() {
        }

        public Builder add_score(Integer r1) {
            this.add_score = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AddScoreForNew build() {
            return new AddScoreForNew(Integer.valueOf(this.add_score), super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<AddScoreForNew> r0 = ProtoAdapter.newMessageAdapter(AddScoreForNew.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ADD_SCORE = 0;
    }

    public AddScoreForNew(Integer r2) {
        this(r2, ByteString.EMPTY);
    }

    public AddScoreForNew(Integer r2, ByteString r3) {
        super(ADAPTER, r3);
        this.add_score = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AddScoreForNew) == true) goto L8;
        return false;
    L8:
        AddScoreForNew r6 = (AddScoreForNew) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.add_score, r6.add_score) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.add_score;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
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
        r0.add_score = this.add_score.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
