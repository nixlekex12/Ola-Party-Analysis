package net.ihago.money.api.micwave;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MicwaveConf extends AndroidMessage<MicwaveConf, Builder> {
    public static final ProtoAdapter<MicwaveConf> ADAPTER = null;
    public static final Parcelable.Creator<MicwaveConf> CREATOR = null;
    public static final Long DEFAULT_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    @WireField(adapter = "net.ihago.money.api.micwave.ResourceUrl#ADAPTER", label = WireField.Label.REPEATED, tag = 5)
    public final List<ResourceUrl> urls;

    public static final class Builder extends Message.Builder<MicwaveConf, Builder> {
        public long id;
        public List<ResourceUrl> urls;

        public Builder() {
            this.urls = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MicwaveConf build() {
            return new MicwaveConf(Long.valueOf(this.id), this.urls, super.buildUnknownFields());
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder urls(List<ResourceUrl> r1) {
            Internal.checkElementsNotNull(r1);
            this.urls = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MicwaveConf> r0 = ProtoAdapter.newMessageAdapter(MicwaveConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
    }

    public MicwaveConf(Long r2, List<ResourceUrl> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public MicwaveConf(Long r2, List<ResourceUrl> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.id = r2;
        this.urls = Internal.immutableCopyOf("urls", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MicwaveConf) == true) goto L8;
        return false;
    L8:
        MicwaveConf r6 = (MicwaveConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L15;
        if (this.urls.equals(r6.urls) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.id;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.urls.hashCode();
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
        r0.id = this.id.longValue();
        r0.urls = Internal.copyOf(this.urls);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
