package pl.droidsonroids.gif;

import androidx.annotation.NonNull;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.Locale;

/* JADX INFO: loaded from: classes12.dex */
public final enum GifError extends Enum<GifError> {
    private static final /* synthetic */ GifError[] $VALUES = null;
    public static final GifError CLOSE_FAILED = null;
    public static final GifError DATA_TOO_BIG = null;
    public static final GifError EOF_TOO_SOON = null;
    public static final GifError IMAGE_DEFECT = null;
    public static final GifError IMG_NOT_CONFINED = null;
    public static final GifError INVALID_BYTE_BUFFER = null;

    @Deprecated
    public static final GifError INVALID_IMG_DIMS = null;
    public static final GifError INVALID_SCR_DIMS = null;
    public static final GifError NOT_ENOUGH_MEM = null;
    public static final GifError NOT_GIF_FILE = null;
    public static final GifError NOT_READABLE = null;
    public static final GifError NO_COLOR_MAP = null;
    public static final GifError NO_ERROR = null;
    public static final GifError NO_FRAMES = null;
    public static final GifError NO_IMAG_DSCR = null;
    public static final GifError NO_SCRN_DSCR = null;
    public static final GifError OPEN_FAILED = null;
    public static final GifError READ_FAILED = null;
    public static final GifError REWIND_FAILED = null;
    public static final GifError UNKNOWN = null;
    public static final GifError WRONG_RECORD = null;

    @NonNull
    public final String description;
    int errorCode;

    static {
        GifError r0 = new GifError("NO_ERROR", 0, 0, "No error");
        NO_ERROR = r0;
        GifError r1 = new GifError("OPEN_FAILED", 1, 101, "Failed to open given input");
        OPEN_FAILED = r1;
        GifError r3 = new GifError("READ_FAILED", 2, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, "Failed to read from given input");
        READ_FAILED = r3;
        GifError r5 = new GifError("NOT_GIF_FILE", 3, 103, "Data is not in GIF format");
        NOT_GIF_FILE = r5;
        GifError r7 = new GifError("NO_SCRN_DSCR", 4, LocationRequest.PRIORITY_LOW_POWER, "No screen descriptor detected");
        NO_SCRN_DSCR = r7;
        GifError r9 = new GifError("NO_IMAG_DSCR", 5, LocationRequest.PRIORITY_NO_POWER, "No image descriptor detected");
        NO_IMAG_DSCR = r9;
        GifError r11 = new GifError("NO_COLOR_MAP", 6, 106, "Neither global nor local color map found");
        NO_COLOR_MAP = r11;
        GifError r12 = new GifError("WRONG_RECORD", 7, 107, "Wrong record type detected");
        WRONG_RECORD = r12;
        GifError r10 = new GifError("DATA_TOO_BIG", 8, 108, "Number of pixels bigger than width * height");
        DATA_TOO_BIG = r10;
        GifError r8 = new GifError("NOT_ENOUGH_MEM", 9, 109, "Failed to allocate required memory");
        NOT_ENOUGH_MEM = r8;
        GifError r6 = new GifError("CLOSE_FAILED", 10, 110, "Failed to close given input");
        CLOSE_FAILED = r6;
        GifError r4 = new GifError("NOT_READABLE", 11, 111, "Given file was not opened for read");
        NOT_READABLE = r4;
        GifError r2 = new GifError("IMAGE_DEFECT", 12, 112, "Image is defective, decoding aborted");
        IMAGE_DEFECT = r2;
        GifError r13 = new GifError("EOF_TOO_SOON", 13, 113, "Image EOF detected before image complete");
        EOF_TOO_SOON = r13;
        GifError r14 = new GifError("NO_FRAMES", 14, 1000, "No frames found, at least one frame required");
        NO_FRAMES = r14;
        GifError r15 = new GifError("INVALID_SCR_DIMS", 15, 1001, "Invalid screen size, dimensions must be positive");
        INVALID_SCR_DIMS = r15;
        GifError r16 = new GifError("INVALID_IMG_DIMS", 16, 1002, "Invalid image size, dimensions must be positive");
        INVALID_IMG_DIMS = r16;
        GifError r17 = new GifError("IMG_NOT_CONFINED", 17, 1003, "Image size exceeds screen size");
        IMG_NOT_CONFINED = r17;
        GifError r18 = new GifError("REWIND_FAILED", 18, 1004, "Input source rewind failed, animation stopped");
        REWIND_FAILED = r18;
        GifError r19 = new GifError("INVALID_BYTE_BUFFER", 19, 1005, "Invalid and/or indirect byte buffer specified");
        INVALID_BYTE_BUFFER = r19;
        GifError r20 = new GifError(GrsBaseInfo.CountryCodeSource.UNKNOWN, 20, -1, "Unknown error");
        UNKNOWN = r20;
        $VALUES = new GifError[]{r0, r1, r3, r5, r7, r9, r11, r12, r10, r8, r6, r4, r2, r13, r14, r15, r16, r17, r18, r19, r20};
    }

    private GifError(String r1, @NonNull int r2, int r3, String r4) {
        super(r1, r2);
        this.errorCode = r3;
        this.description = r4;
    }

    static GifError fromCode(int r5) {
        GifError[] r0 = values();
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L8;
        GifError r3 = r0[r2];
        if (r3.errorCode == r5) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r3;
    L8:
        GifError r4 = UNKNOWN;
        r4.errorCode = r5;
        return r4;
    }

    public static GifError valueOf(String r1) {
        return (GifError) Enum.valueOf(GifError.class, r1);
    }

    public static GifError[] values() {
        return (GifError[]) $VALUES.clone();
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    String getFormattedDescription() {
        return String.format(Locale.ENGLISH, "GifError %d: %s", new Object[]{Integer.valueOf(this.errorCode), this.description});
    }
}
