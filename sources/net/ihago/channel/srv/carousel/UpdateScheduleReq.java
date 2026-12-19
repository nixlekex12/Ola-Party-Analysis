package net.ihago.channel.srv.carousel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UpdateScheduleReq extends AndroidMessage<UpdateScheduleReq, Builder> {
    public static final ProtoAdapter<UpdateScheduleReq> ADAPTER = null;
    public static final Parcelable.Creator<UpdateScheduleReq> CREATOR = null;
    public static final String DEFAULT_COUNTRY = "";
    public static final String DEFAULT_OPERATION_AREA = "";
    public static final String DEFAULT_REGION = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.carousel.ClientScheduleItem#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<ClientScheduleItem> client_schedule;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String country;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String operation_area;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String region;

    @WireField(adapter = "net.ihago.channel.srv.carousel.ScheduleItem#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<ScheduleItem> schedule;

    public static final class Builder extends Message.Builder<UpdateScheduleReq, Builder> {
        public List<ClientScheduleItem> client_schedule;
        public String country;
        public String operation_area;
        public String region;
        public List<ScheduleItem> schedule;

        public Builder() {
            this.schedule = Internal.newMutableList();
            this.client_schedule = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UpdateScheduleReq build() {
            return new UpdateScheduleReq(this.region, this.country, this.schedule, this.client_schedule, this.operation_area, super.buildUnknownFields());
        }

        public Builder client_schedule(List<ClientScheduleItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.client_schedule = r1;
            return this;
        }

        public Builder country(String r1) {
            this.country = r1;
            return this;
        }

        public Builder operation_area(String r1) {
            this.operation_area = r1;
            return this;
        }

        public Builder region(String r1) {
            this.region = r1;
            return this;
        }

        public Builder schedule(List<ScheduleItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.schedule = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UpdateScheduleReq> r0 = ProtoAdapter.newMessageAdapter(UpdateScheduleReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public UpdateScheduleReq(String r8, String r9, List<ScheduleItem> r10, List<ClientScheduleItem> r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public UpdateScheduleReq(String r2, String r3, List<ScheduleItem> r4, List<ClientScheduleItem> r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.region = r2;
        this.country = r3;
        this.schedule = Internal.immutableCopyOf("schedule", r4);
        this.client_schedule = Internal.immutableCopyOf("client_schedule", r5);
        this.operation_area = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UpdateScheduleReq) == true) goto L8;
        return false;
    L8:
        UpdateScheduleReq r6 = (UpdateScheduleReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.region, r6.region) == false) goto L21;
        if (Internal.equals(this.country, r6.country) == false) goto L21;
        if (this.schedule.equals(r6.schedule) == false) goto L21;
        if (this.client_schedule.equals(r6.client_schedule) == false) goto L21;
        if (Internal.equals(this.operation_area, r6.operation_area) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.region;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.country;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((((r5 + r7) * 37) + this.schedule.hashCode()) * 37) + this.client_schedule.hashCode()) * 37;
        String r9 = this.operation_area;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.region = this.region;
        r0.country = this.country;
        r0.schedule = Internal.copyOf(this.schedule);
        r0.client_schedule = Internal.copyOf(this.client_schedule);
        r0.operation_area = this.operation_area;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
