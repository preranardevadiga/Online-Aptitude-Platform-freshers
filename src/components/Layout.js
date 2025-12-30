import { useLocation } from 'react-router-dom';
import Navbar from './Navbar';

function Layout({ children }) {
  const location = useLocation();
  
  // Pages where navbar should NOT appear
  const noNavbarRoutes = ['/', '/login', '/signup', '/auth-options'];
  
  // Check if current route should show navbar
  const showNavbar = !noNavbarRoutes.includes(location.pathname);

  return (
    <>
      {showNavbar && <Navbar />}
      <div style={{ paddingTop: showNavbar ? '70px' : '0' }}>
        {children}
      </div>
    </>
  );
}

export default Layout;
