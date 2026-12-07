package mirror.android.net.vpn;

import android.os.IBinder;
import android.os.IInterface;

import mirror.MethodParams;
import mirror.RefClass;
import mirror.RefStaticMethod;

public class IVpnManager {
    public static Class<?> TYPE = RefClass.load(IVpnManager.class, "android.net.IVpnManager");

    public static class Stub {
        public static Class<?> TYPE = RefClass.load(Stub.class, "android.net.IVpnManager$Stub");
        @MethodParams({IBinder.class})
        public static RefStaticMethod<IInterface> asInterface;
    }
}
