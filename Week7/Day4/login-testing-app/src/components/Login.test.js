import { cleanup, render, screen } from '@testing-library/react';
import Login from './Login';

// cleanup dom after each
afterEach(cleanup);

describe('Login Component Testing', () => {
    test('should display login heading', () => {
        render(<Login />);
        const heading = screen.getByRole('heading', {name: 'Login'});
        expect(heading).toBeInTheDocument();
    })

    test('should display email input field', () => {
        render(<Login />);
        const emailInput = screen.getByPlaceholderText('Enter Email');
        expect(emailInput).toBeInTheDocument();
    })

    test('should display password input field', () => {
        render(<Login />);
        const passInput = screen.getByPlaceholderText('Enter Password');
        expect(passInput).toBeInTheDocument();
    })

    test('should display login button', () => {
        render(<Login />);
        const button = screen.getByRole('button');
        expect(button).toBeInTheDocument();
    })

    test('should have correct input types', () => {
        render(<Login />);
        const emailInput = screen.getByPlaceholderText('Enter Email');
        const passInput = screen.getByPlaceholderText('Enter Password');
        expect(emailInput).toHaveAttribute('type', 'email');
        expect(passInput).toHaveAttribute('type', 'password');        
    })
});