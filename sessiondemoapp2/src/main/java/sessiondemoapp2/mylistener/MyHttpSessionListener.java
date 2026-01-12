package sessiondemoapp2.mylistener;

import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;

public class MyHttpSessionListener implements HttpSessionListener{
	public static int count=0;
	@Override
public void sessionCreated(HttpSessionEvent se) {
	++count;
}
@Override
	public void sessionDestroyed(HttpSessionEvent se) {
		--count;
	}
}
