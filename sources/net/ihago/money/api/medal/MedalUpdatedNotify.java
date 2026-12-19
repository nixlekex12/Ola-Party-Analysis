package net.ihago.money.api.medal;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MedalUpdatedNotify extends AndroidMessage<MedalUpdatedNotify, Builder> {
    public static final ProtoAdapter<MedalUpdatedNotify> ADAPTER = null;
    public static final Parcelable.Creator<MedalUpdatedNotify> CREATOR = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 1)
    public final List<Integer> medal_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uid;

    public static final class Builder extends Message.Builder<MedalUpdatedNotify, Builder> {
        public List<Integer> medal_ids;
        public long uid;

        public Builder() {
            this.medal_ids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MedalUpdatedNotify build() {
            return new MedalUpdatedNotify(this.medal_ids, Long.valueOf(this.uid), super.buildUnknownFields());
        }

        public Builder medal_ids(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.medal_ids = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<MedalUpdatedNotify> r0 = ProtoAdapter.newMessageAdapter(MedalUpdatedNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
    }

    public MedalUpdatedNotify(List<Integer> r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public MedalUpdatedNotify(List<Integer> r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.medal_ids = Internal.immutableCopyOf("medal_ids", r2);
        this.uid = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MedalUpdatedNotify) == true) goto L8;
        return false;
    L8:
        MedalUpdatedNotify r6 = (MedalUpdatedNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.medal_ids.equals(r6.medal_ids) == false) goto L15;
        if (Internal.equals(this.uid, r6.uid) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.medal_ids.hashCode()) * 37;
        Long r2 = this.uid;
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
        r0.medal_ids = Internal.copyOf(this.medal_ids);
        r0.uid = this.uid.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
